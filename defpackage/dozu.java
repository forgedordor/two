package defpackage;

import java.io.IOException;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dozu extends fcyz implements fdat {
    int a;
    final /* synthetic */ dpao b;
    final /* synthetic */ boolean c;
    final /* synthetic */ String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dozu(dpao dpaoVar, boolean z, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dpaoVar;
        this.c = z;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dozu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r5.bV(true, r4) == r0) goto L26;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Object next;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            if (!(e instanceof RuntimeException) && (!(e instanceof IOException) || !dpao.bo(this.b).b)) {
                throw e;
            }
            ((ekrd) ((ekrd) dpao.a.i()).g(e).h("com/google/android/libraries/compose/sticker/ui/screen/StickerScreen$onViewCreated$10$onStickerPackFavoriteChanged$1", "invokeSuspend", 192, "StickerScreen.kt")).q("Unable to update favorites.");
        }
        if (i == 0) {
            fctl.b(obj);
            dpao dpaoVar = this.b;
            this.a = 1;
            obj = dpao.by(dpaoVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        String str = this.d;
        Iterator it = ((Iterable) obj).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (fdbq.f(((doyu) next).a, str)) {
                break;
            }
        }
        doyu doyuVar = (doyu) next;
        if (doyuVar != null) {
            doyuVar.f = this.c;
        }
        dpao dpaoVar2 = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dozu(this.b, this.c, this.d, fcxyVar);
    }
}
