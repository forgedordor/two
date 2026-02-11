package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctrs extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctrs(ctsy ctsyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctrs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ctsy ctsyVar = this.b;
            ctsyVar.s.d("has_pending_profile_photo_picker_result", false);
            afzc afzcVar = (afzc) ctsyVar.h.b();
            agfi agfiVar = new agfi("com.google.android.apps.messaging.ui.profilephotopicker");
            this.a = 1;
            obj = afzcVar.f(agfiVar, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        adh adhVar = (adh) obj;
        Intent intent = adhVar.b;
        Uri uri = null;
        if (intent != null) {
            if (adhVar.a != -1) {
                intent = null;
            }
            if (intent != null) {
                uri = (Uri) (Build.VERSION.SDK_INT > 33 ? (Parcelable) intent.getParcelableExtra("output", Uri.class) : intent.getParcelableExtra("output"));
            }
        }
        this.b.h(uri);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctrs(this.b, fcxyVar);
    }
}
