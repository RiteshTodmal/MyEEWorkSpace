package com.ninfinity;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class MyCustomTag2 extends TagSupport{
	int number;

	@Override
	public int doStartTag() throws JspException {
		// TODO Auto-generated method stub
		
		
		
		try {
			JspWriter out = pageContext.getOut();
			out.print("<h2>Table of "+number+" is : </h2><hr>");
			for(int i=1;i<=10;i++) {
				out.print("<h5>"+number+" X "+i+" = "+(number*i)+"</h5>");
			}
			
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return SKIP_BODY;
	}

	public void setNumber(int number) {
		this.number = number;
	}
	
	

}
