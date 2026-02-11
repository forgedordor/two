package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class curm extends fcyz implements fdat {
    int a;
    final /* synthetic */ curo b;
    final /* synthetic */ efwo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public curm(curo curoVar, efwo efwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = curoVar;
        this.c = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((curm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r4.f(r1, r3) == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        curo curoVar = this.b;
        efwo efwoVar = this.c;
        efwoVar.getClass();
        this.a = 1;
        obj = curoVar.e(efwoVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            curo curoVar2 = this.b;
            efwo efwoVar2 = this.c;
            efwoVar2.getClass();
            this.a = 2;
        } else {
            View viewFindViewById = this.b.a.a.findViewById(R.id.hqms_preference_login_prompt_text_view);
            viewFindViewById.getClass();
            viewFindViewById.setVisibility(0);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new curm(this.b, this.c, fcxyVar);
    }
}
