package authorization.Config.security;

import org.springframework.stereotype.Component;

@Component
public class DemoConditionEvaluator {

    public boolean condition() {
        return true; //200 OK
        //   return false;// forbidden
    }
}
