// Source code is decompiled from a .class file using FernFlower decompiler.
import java.io.FileInputStream;

class First {
   First() {
   }

   public static void main(String[] var0) {
      try {
         try (FileInputStream var1 = new FileInputStream(var0[0])) {
            int var2 = var1.available();
            byte[] var3 = new byte[var2];
            var1.read(var3);
            String var4 = new String(var3);
            System.out.println(var4);
         }
      } catch (Exception var5) {
         var5.printStackTrace();
      }

   }
}
