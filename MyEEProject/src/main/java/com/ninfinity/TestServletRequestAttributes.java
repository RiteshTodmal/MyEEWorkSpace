package com.ninfinity;

import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestAttributeListener;

public class TestServletRequestAttributes implements ServletRequestAttributeListener {

	@Override
	public void attributeAdded(ServletRequestAttributeEvent srae) {
		System.out.println("WOW : The Attribute Is Added to " + this.getClass().getName());
		System.out.println("The Name Is: "+ srae.getName());
	}

	@Override
	public void attributeRemoved(ServletRequestAttributeEvent srae) {
		System.out.println("So SAD : The Attribute Is Removed from "+ this.getClass().getName());
		System.out.println("The Name Is: "+ srae.getName());
		
	}

	@Override
	public void attributeReplaced(ServletRequestAttributeEvent srae) {
		System.out.println("WOW : The Attribute Is Replaced to "+this.getClass().getName());
		System.out.println("The Name Is: "+ srae.getName());
	}

	
}
