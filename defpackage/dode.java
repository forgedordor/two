package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dode implements dpyb {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/gifsticker/ui/screen/search/GifStickerSearchRenderer");
    public final fdjx b;
    public final doam c;
    public final dobm d;
    public final fdat e;
    public final fdat f;
    public final fdap g;
    public final fdae h;
    public fdlr i;
    public fdlr j;
    public final dpxz k;
    public final docs l;
    private final fcsu m;
    private final int n;
    private final fdap o = new fdap() { // from class: doct
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            ((Boolean) obj).booleanValue();
            return fctx.a;
        }
    };
    private final dpxy p;
    private final fctc q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dode(fdjx fdjxVar, doam doamVar, fcsu fcsuVar, dobm dobmVar, int i, docs docsVar, fdat fdatVar, fdat fdatVar2, fdap fdapVar, fdae fdaeVar) {
        this.b = fdjxVar;
        this.c = doamVar;
        this.m = fcsuVar;
        this.d = dobmVar;
        this.l = docsVar;
        this.e = fdatVar;
        this.f = fdatVar2;
        this.g = fdapVar;
        this.h = fdaeVar;
        this.n = i;
        this.p = dobmVar.e() ? (dpxy) fcsuVar.b() : new docx();
        this.k = new dodd(this);
        this.q = fctd.a(new fdae() { // from class: docu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dode dodeVar = this.a;
                if (dodeVar.d.c()) {
                    return new docv(dodeVar);
                }
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final int a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final dpxt b() {
        return (dpxt) this.q.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final dpxy c() {
        return this.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final dpxz d() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final fdap e() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpyb
    public final /* synthetic */ void f() {
        dpya.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r7 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r7 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, fcxy fcxyVar) throws Throwable {
        docw docwVar;
        if (fcxyVar instanceof docw) {
            docwVar = (docw) fcxyVar;
            int i = docwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                docwVar.c = i - Integer.MIN_VALUE;
            } else {
                docwVar = new docw(this, fcxyVar);
            }
        }
        Object objF = docwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = docwVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            if (true == fdgn.H(str)) {
                str = null;
            }
            if (str != null) {
                doam doamVar = this.c;
                docwVar.c = 1;
                objF = doamVar.f(str, docwVar);
            } else {
                doam doamVar2 = this.c;
                docwVar.c = 2;
                objF = doamVar2.d(docwVar);
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            Iterable iterable = (Iterable) objF;
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((doan) it.next()).a);
            }
            return arrayList;
        }
        fctl.b(objF);
        List list = (List) objF;
        if (list != null) {
            return list;
        }
        doam doamVar22 = this.c;
        docwVar.c = 2;
        objF = doamVar22.d(docwVar);
    }
}
