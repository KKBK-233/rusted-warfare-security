package com.corrodinggames.rts.java;

import org.lwjgl.opengl.Display;

public class c extends Thread {
   public c(b var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      while (true) {
         try {
            Thread.sleep(1L);
         } catch (InterruptedException var2) {
         }

         Display.processMessages();
      }
   }
}
