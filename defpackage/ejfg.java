package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejfg extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ejfj c;
    final /* synthetic */ Bitmap d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejfg(ejfj ejfjVar, Bitmap bitmap, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ejfjVar;
        this.d = bitmap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ejfg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Object objA;
        Throwable thC;
        Object obj2;
        ejfj ejfjVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        if (i == 0) {
            fctl.b(obj);
            ejfj ejfjVar2 = this.c;
            ((ekrd) ejfjVar2.e.h().h("com/google/chat/smartmessaging/penpal/ui/EmotifyViewModel$onSelectEmote$1", "invokeSuspend", 301, "EmotifyViewModel.kt")).q("ViewModel onClipSticker");
            obj2 = this.d;
            dncj dncjVar = ejfjVar2.w;
            doig doigVar = new doig(doid.a, "png");
            this.e = ejfjVar2;
            this.a = obj2;
            this.b = 1;
            Object objA2 = dncjVar.a(doigVar, this);
            if (objA2 != fcylVar) {
                ejfjVar = ejfjVar2;
                obj = objA2;
            }
            return fcylVar;
        }
        if (i != 1) {
            objA = (Uri) this.e;
            fctl.b(obj);
            ejfj ejfjVar3 = this.c;
            thC = fctk.c(objA);
            if (thC == null) {
                abvd abvdVar = ejfjVar3.x;
                if (abvdVar != null) {
                    abvdVar.b(dnwz.c);
                }
                throw new Exception("Can't create URI from temp file", thC);
            }
            Uri uri = (Uri) objA;
            this.d.recycle();
            Bitmap bitmap = (Bitmap) ejfjVar3.m.a();
            if (bitmap != null) {
                bitmap.recycle();
            }
            ejfjVar3.r.f(uri);
            return fctx.a;
        }
        obj2 = this.a;
        ejfjVar = (ejfj) this.e;
        fctl.b(obj);
        Uri uri2 = (Uri) obj;
        ejfv ejfvVar = (ejfv) ejfjVar.c.b();
        boolean z = ejfjVar.k;
        this.e = uri2;
        this.a = null;
        this.b = 2;
        if (ejfvVar.a((Bitmap) obj2, uri2, z) != fcylVar) {
            objA = uri2;
            ejfj ejfjVar32 = this.c;
            thC = fctk.c(objA);
            if (thC == null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ejfg ejfgVar = new ejfg(this.c, this.d, fcxyVar);
        ejfgVar.e = obj;
        return ejfgVar;
    }
}
