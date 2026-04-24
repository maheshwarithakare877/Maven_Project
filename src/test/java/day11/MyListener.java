package day11;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MyListener implements WebDriverListener
{
@Override
    public void beforeClick(WebElement element) {
        System.out.println("Before Clicking on :"+element);
    }
@Override
    public void afterClick(WebElement element)
    {
        System.out.println("Element Click Success : "+element);
    }


    public void onError(Object target, Method method, Object[]args, InvocationTargetException e)
    {
  System.out.println("Just an error Notification massage");
    }

}
