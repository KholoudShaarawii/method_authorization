package authorization.Config.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreFilter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Test {


    @GetMapping("/test1")
    @PreAuthorize("hasAuthority('read')")
    public String test1() {
        return "test1";
    }

    @GetMapping("/test2")
    @PreAuthorize("hasAnyAuthority('read','write')")
    public String test2() {
        return "test2";
    }

    @GetMapping("/test/{name}")
    @PreAuthorize("#something == authentication.name or hasAnyAuthority ('write','read')")
    // check that the URL value matches the username of the logged-in "authenticated" user.
    public String test3(@PathVariable("name") String something) { //Access is allowed only for a specific user by username, check prevents users from accessing or modifying resources that do not belong to them.
        return "test3";
    }

    /* Spring checks the custom authorization condition before the method runs. @PreAuthorize calls demoConditionEvaluator.condition() from the Spring container. If condition() returns true -> the method runs and returns 200 OK. If condition() returns false -> the method does not run and returns 403 Forbidden. If the username/password are invalid -> 401 Unauthorized before reaching this check.*/
    @GetMapping("/demo/{name}")
    @PreAuthorize("@demoConditionEvaluator.condition()")
    //Custom Authorization Logic,Get the bean from the Spring container, Instead of writing the whole condition inside @PreAuthorize, you create a class that contains a method returning true or false.
    public String demo() {
        return "demo";
    }

    @GetMapping("/demo2/{name}")
    @PostAuthorize("returnObject=='demo2'") //Restrict the access to some returned value
    public String demo2() {
        System.out.println("run");
        return "demo2";
    }
/* @PostAuthorize runs after the method is executed.
 This means the data is fetched inside the server first, then Spring Security checks the returned object.
If the returned object matches the current authenticated user,the response is allowed.
 If it does not match, Spring blocks the response with 403 Forbidden.
/*This is acceptable for read-only methods because no data is changed.
 But it is not suitable for create, update, or delete operations,
 because these methods change data inside the server before the security check happens.
*/


    @GetMapping("/demo3")
    @PreFilter("filterObject.contains('a')") //["abcd", "bcdr", "qaas", "tygh"]
    public String demo3(@RequestBody List<String> values) {
        System.out.println("Values" + values); //Values[abcd, qaas]
        return "demo3";

    }
/*
Used when the method receives a collection, and we want to allow the user to work only with the items that belong to them.
   Unauthorized items are removed before entering the method. The method runs only after the filtering process is completed.

   Original List
        ↓
   Filter unauthorized items
        ↓
   Method runs with the filtered list

filterObject = current item inside the collection
*/

/*Use @PreFilter when the input data comes from the client as a List and needs to be filtered before the method runs.

Use @PostFilter when the method returns a List and the result needs to be filtered before being sent to the client.*/
    @GetMapping("/demo4")
    @PostFilter("filterObject.contains('a')")
    public List<String> demo6() {
        return new ArrayList<>(
                List.of("abcd", "wert", "qaaz", "wrty")); /*[ "abcd", "qaaz"]*/
    }
    /*@PostFilter needs to modify the returned collection by removing items that do not match the filter condition. List.of() returns an immutable (read-only) list, so Spring cannot remove items from it. This causes: UnsupportedOperationException Solution: Return a mutable list instead, such as ArrayList.*/


}