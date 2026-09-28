package com.assurance.platform.ui;

import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.*;

@Route("login")
@PageTitle("Sign in | Assurance Intelligence")
public class LoginView extends VerticalLayout {
    public LoginView() {
        addClassName("login-view");
        H1 title=new H1("Assurance Intelligence");
        Paragraph subtitle=new Paragraph("Enterprise assurance, analytics and risk intelligence");
        Div note=new Div();
        note.addClassName("demo-note");
        note.setText("Demo: owner@demo.local / Demo123!");
        Html form = new Html("<form method='post' action='/login'>" +
            "<label>Email</label><input name='username' type='email' style='width:100%;box-sizing:border-box;margin:6px 0 14px;padding:10px'>" +
            "<label>Password</label><input name='password' type='password' style='width:100%;box-sizing:border-box;margin:6px 0 18px;padding:10px'>" +
            "<button type='submit' style='width:100%;padding:11px;border:0;border-radius:8px;background:#071a33;color:white;font-weight:700'>Sign in</button>" +
            "</form>");
        add(title,subtitle,note,form);
    }
}
