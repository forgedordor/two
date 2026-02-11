package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kdc implements kal {
    public static final kdc a = new kdc();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private kdc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kal
    public final Typeface a(Context context, kam kamVar) {
        Objects.toString(kamVar);
        throw new IllegalStateException("GoogleFont only support async loading: ".concat(String.valueOf(kamVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    @Override // defpackage.kal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, kam kamVar, fcxy fcxyVar) {
        int i;
        if (!(kamVar instanceof kcz)) {
            throw new IllegalArgumentException("Only GoogleFontImpl supported (actual " + kamVar + ')');
        }
        kcz kczVar = (kcz) kamVar;
        StringBuilder sb = new StringBuilder("name=");
        sb.append(kczVar.c);
        sb.append("&weight=");
        kcc kccVar = kczVar.e;
        sb.append(kccVar.i);
        sb.append("&italic=");
        int i2 = kczVar.f;
        int i3 = 0;
        sb.append(kbw.b(0, 1) ? 1 : 0);
        sb.append("&besteffort=true");
        String string = sb.toString();
        kcx kcxVar = kczVar.d;
        lat latVar = new lat(string);
        boolean z = kccVar.compareTo(kcc.h) >= 0;
        boolean zB = kbw.b(0, 1);
        boolean z2 = z;
        if (!zB) {
            if (!zB) {
                i3 = 2;
            } else if (z2) {
                i = 1;
            }
            i = i3;
        } else if (z) {
            i3 = 3;
            i = i3;
        } else {
            z2 = false;
            if (!zB) {
            }
            i = i3;
        }
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        kdb kdbVar = new kdb(fdiuVar, kamVar);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        lbf.a(context, lbb.a(latVar), i, false, 0, Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(looperMyLooper) : new Handler(looperMyLooper), kdbVar);
        return fdiuVar.m();
    }
}
