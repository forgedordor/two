package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import j$.util.function.Consumer$CC;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adde implements addh {
    public final Context a;
    public final String b;
    public float c = 1.0f;
    private final eosc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adde(Context context, eosc eoscVar, String str) {
        this.a = context;
        this.d = eoscVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.addh
    public final float a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.addh
    public final Drawable b() {
        final qof qofVar = new qof();
        Callable callable = new Callable() { // from class: addc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                adde addeVar = this.a;
                return qnu.a(addeVar.a, addeVar.b);
            }
        };
        eosc eoscVar = this.d;
        eijx.g(callable, eoscVar).k(auvh.c(new Consumer() { // from class: addd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                adde addeVar = this.a;
                float f = addeVar.a.getResources().getDisplayMetrics().density * 48.0f;
                Object obj2 = ((qol) obj).a;
                if (obj2 != null) {
                    qofVar.v((qnm) obj2);
                    addeVar.c = f / r4.i.right;
                }
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }), eoscVar);
        return qofVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.addh
    public final void c(Drawable drawable, int i) {
        ((qof) drawable).g(new qst("**"), qok.a, new qxc(Integer.valueOf(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r4
      0x0012: PHI (r4v4 float) = (r4v2 float), (r4v3 float) binds: [B:7:0x0010, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.addh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Drawable drawable, float f, boolean z) {
        qof qofVar = (qof) drawable;
        float f2 = true != z ? 1.0f : 0.6f;
        ejwl.a(true);
        if (f > f2) {
            f = f2;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
            }
        }
        qofVar.s(f);
    }
}
