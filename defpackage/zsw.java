package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zsw extends fcyz implements fdap {
    int a;
    final /* synthetic */ alff b;
    final /* synthetic */ ztv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsw(alff alffVar, ztv ztvVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = alffVar;
        this.c = ztvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ztv ztvVar;
        String strD;
        Intent intentC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = false;
        fctl.b(obj);
        if (i == 0) {
            alff alffVar = this.b;
            if (alffVar.a() == alfd.e) {
                ztv ztvVar2 = this.c;
                alfe alfeVar = (alfe) alffVar;
                this.a = 1;
                String strD2 = alfeVar.d();
                if (strD2 == null) {
                    obj = false;
                } else {
                    String strE = alfeVar.e();
                    ztvVar2.m(11);
                    obj = ((aspd) ztvVar2.E.b()).a(strD2, strE, this);
                }
                if (obj == fcylVar) {
                    return fcylVar;
                }
                if (((Boolean) obj).booleanValue()) {
                }
            }
            ztvVar = this.c;
            strD = ((alfe) this.b).d();
            if (strD != null) {
                ((ekrd) ztv.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "getWebIntent", 1182, "SuggestionUiAdapterImpl.kt")).q("suggestion type web has empty uri. Cannot create web intent.");
                intentC = null;
                if (intentC != null) {
                    ztvVar.m(1);
                    z = true;
                }
            }
        } else if (((Boolean) obj).booleanValue()) {
            ztvVar = this.c;
            strD = ((alfe) this.b).d();
            if (strD != null || strD.length() == 0) {
                ((ekrd) ztv.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "getWebIntent", 1182, "SuggestionUiAdapterImpl.kt")).q("suggestion type web has empty uri. Cannot create web intent.");
                intentC = null;
            } else {
                intentC = ((cpbz) ztvVar.v.b()).c(strD);
            }
            if (intentC != null && ((cpbz) ztvVar.v.b()).e(intentC)) {
                ztvVar.m(1);
                z = true;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new zsw(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
