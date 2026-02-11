package defpackage;

import android.webkit.WebView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlsp {
    public final fdue a;
    public final hox b;
    private final hox c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlsp(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.a = fdun.e(0, 0, 0, 7);
        hsi hsiVar = hsi.a;
        this.b = new hpl(false, hsiVar);
        this.c = new hpl(false, hsiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(WebView webView, fcxy fcxyVar) throws Throwable {
        dlsm dlsmVar;
        if (fcxyVar instanceof dlsm) {
            dlsmVar = (dlsm) fcxyVar;
            int i = dlsmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlsmVar.c = i - Integer.MIN_VALUE;
            } else {
                dlsmVar = new dlsm(this, fcxyVar);
            }
        }
        Object obj = dlsmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlsmVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdjq fdjqVar = fdkq.a;
            fdmi fdmiVar = fdzb.a;
            dlso dlsoVar = new dlso(this, webView, null);
            dlsmVar.c = 1;
            if (fdin.a(fdmiVar, dlsoVar, dlsmVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        this.b.b(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        this.c.b(Boolean.valueOf(z));
    }
}
