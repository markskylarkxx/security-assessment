//package com.security.core.aspect;
//
//import lombok.extern.slf4j.Slf4j;
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.annotation.AfterReturning;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.aspectj.lang.annotation.Pointcut;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//
//@Slf4j
//@Aspect
//@Component
//public class LoggingAspect {
//
//    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
//    public void restController() {}
//
//    @Before("restController()")
//    public void logMethodEntry(JoinPoint joinPoint) {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        String username = authentication != null && authentication.isAuthenticated()
//                ? authentication.getName()
//                : "anonymous";
//
//        log.info("User: {} - Executing: {}.{}()",
//                username,
//                joinPoint.getSignature().getDeclaringTypeName(),
//                joinPoint.getSignature().getName());
//    }
//
//    @AfterReturning(pointcut = "restController()", returning = "result")
//    public void logMethodExit(JoinPoint joinPoint, Object result) {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        String username = authentication != null && authentication.isAuthenticated()
//                ? authentication.getName()
//                : "anonymous";
//
//        log.info("User: {} - Completed: {}.{}()",
//                username,
//                joinPoint.getSignature().getDeclaringTypeName(),
//                joinPoint.getSignature().getName());
//    }
//}
