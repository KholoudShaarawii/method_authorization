# Spring Security Authorization Practice

This project focused on understanding Spring Security method authorization.


# Main topics covered:

* HTTP Basic Authentication
* In-memory users with authorities
* `SecurityFilterChain`
* Endpoint Authorization using `mvcMatchers`
* Method Authorization using annotations
* Difference between Authentication and Authorization
* Difference between Endpoint Authorization and Method Authorization
* Using `@PreAuthorize`
* Using `@PostAuthorize`
* Using `@PreFilter`
* Using `@PostFilter`
* Understanding `SecurityContext`
* Understanding AOP Proxy and Method Security Interceptor
  
# Practical Takeaway

Spring Security is not only about authenticating users.

It is also about authorization and controlling:

* who can access a URL
* who can execute a method
* who owns the requested data
* which objects are allowed to enter or leave a method through input and output collections


For complex rules, the annotation can also call a custom security helper bean that contains the business authorization logic.
