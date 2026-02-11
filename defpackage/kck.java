package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kck implements kcj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Typeface d(String str, kcc kccVar, int i) {
        if (kbw.b(i, 0) && fdbq.f(kccVar, kcc.e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), kccVar.i, kbw.b(i, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kcj
    public final Typeface a(kcc kccVar, int i) {
        return d(null, kccVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kcj
    public final Typeface b(kce kceVar, kcc kccVar, int i) {
        return d(kceVar.f, kccVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    @Override // defpackage.kcj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface c(String str, kcc kccVar, kca kcaVar, Context context) {
        Typeface typefaceD;
        kce kceVar = kbj.b;
        if (fdbq.f(str, kceVar.f)) {
            typefaceD = b(kceVar, kccVar, 0);
        } else {
            kce kceVar2 = kbj.c;
            if (fdbq.f(str, kceVar2.f)) {
                typefaceD = b(kceVar2, kccVar, 0);
            } else {
                kce kceVar3 = kbj.d;
                if (fdbq.f(str, kceVar3.f)) {
                    typefaceD = b(kceVar3, kccVar, 0);
                } else {
                    kce kceVar4 = kbj.e;
                    if (fdbq.f(str, kceVar4.f)) {
                        typefaceD = b(kceVar4, kccVar, 0);
                    } else if (str.length() == 0) {
                        typefaceD = null;
                    } else {
                        typefaceD = d(str, kccVar, 0);
                        if (fdbq.f(typefaceD, Typeface.create(Typeface.DEFAULT, kccVar.i, kbw.b(0, 1))) || fdbq.f(typefaceD, d(null, kccVar, 0))) {
                        }
                    }
                }
            }
        }
        return kcm.a(typefaceD, kcaVar, context);
    }
}
