package com.dong.base;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("prototype")
public class User {
    private long Id;
    private String Email;
    private String Name;

    public void setId(long Id){this.Id = Id;}
    public long getId(){return this.Id;}
    public void setEmail(String Email){this.Email = Email;}
    public String getEmail(){return this.Email;}
    public void setName(String Name){this.Name = Name;}
    public String getName(){return this.Name;}
}
