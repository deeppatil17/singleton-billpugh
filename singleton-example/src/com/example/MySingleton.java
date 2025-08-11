//Bill Pugh
package com.example;

import java.io.ObjectStreamException;
import java.io.Serializable;

public final class MySingleton implements Serializable { //class declr
	
	//variables
	private static final long serialVersionID=1L;
	
	private static final ThreadLocal<Boolean> INITIAZING=new ThreadLocal<>();
	
	//construction
	private MySingleton() {
		//Block reflection
		if(!Boolean.TRUE.equals(INITIAZING.get())) {
			throw new IllegalStateException("Use getInstance();reflection isnot allowed");
		}
	}
	
	//helper
	private static class Holder{
		private static final MySingleton INSTANCE;
		static{
			INITIAZING.set(true);
			try {
				INSTANCE=new MySingleton();
			}finally {
				INITIAZING.remove();
			}
		}
	}
	
	//global access point: getter
	public static MySingleton getInstance() {
		return Holder.INSTANCE;
	}
	
	//serialization guard
	private Object readResolve() throws ObjectStreamException{
		return getInstance();
	}
	
	//cloning guards
	protected Object clone() throws CloneNotSupportedException{
		throw new CloneNotSupportedException("Singleton can not be cloned!");
	}

}
