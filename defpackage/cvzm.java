package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvzm extends fcyz implements fdat {
    int a;
    final /* synthetic */ cvzp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvzm(cvzp cvzpVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cvzpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cvzm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
    
        if (r7 == r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r7 != r0) goto L10;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Uri uri;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            cvzp cvzpVar = this.b;
            cvzpVar.g.d("has_pending_profile_photo_picker_result", true);
            if (cvzpVar.j.a()) {
                afzc afzcVar = (afzc) cvzpVar.l.b();
                afzx afzxVar = cvzpVar.e;
                this.a = 1;
                obj = afzcVar.f(afzxVar, this);
            } else {
                afzc afzcVar2 = (afzc) cvzpVar.l.b();
                aek aekVar = new aek();
                aeg aegVar = aeg.a;
                aed.a();
                aed.a();
                agau agauVar = new agau("com.google.android.apps.messaging.ui.profilephotopicker", aekVar, adu.a(aegVar));
                this.a = 2;
                obj = afzcVar2.f(agauVar, this);
            }
            return fcylVar;
        }
        uri = i != 1 ? (Uri) obj : (Uri) obj;
        cvzp cvzpVar2 = this.b;
        cvzpVar2.g.d("has_pending_profile_photo_picker_result", false);
        cvzpVar2.b(uri);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cvzm(this.b, fcxyVar);
    }
}
