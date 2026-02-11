package defpackage;

import android.graphics.Typeface;
import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kby {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(int i, Object obj, kbh kbhVar, kcc kccVar, int i2) {
        boolean z;
        boolean zB;
        if (obj instanceof Typeface) {
            if ((i & 1) == 0 || fdbq.f(kbhVar.b(), kccVar)) {
                z = false;
                if ((i & 2) == 0) {
                    kbhVar.c();
                    boolean z2 = !kbw.b(i2, 0);
                    if (z2 || z) {
                        if (Build.VERSION.SDK_INT < 28) {
                            return Typeface.create((Typeface) obj, kas.a(z, z2 && kbw.b(i2, 1)));
                        }
                        int i3 = z ? kccVar.i : kbhVar.b().i;
                        if (z2) {
                            zB = kbw.b(i2, 1);
                        } else {
                            kbhVar.c();
                            zB = kbw.b(0, 1);
                        }
                        return Typeface.create((Typeface) obj, i3, zB);
                    }
                }
            } else {
                kcc kccVar2 = kcc.c;
                if (kccVar.compareTo(kccVar2) >= 0 && kbhVar.b().compareTo(kccVar2) < 0) {
                    z = true;
                }
                if ((i & 2) == 0) {
                }
            }
        }
        return obj;
    }
}
