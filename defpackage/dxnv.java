package defpackage;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxnv extends fcyz implements fdat {
    long a;
    int b;
    final /* synthetic */ dxnz c;
    final /* synthetic */ List d;
    final /* synthetic */ Map e;
    final /* synthetic */ dxnq f;
    final /* synthetic */ dxha g;
    final /* synthetic */ evjz h;
    final /* synthetic */ int i;
    final /* synthetic */ dxnj j;
    final /* synthetic */ String k;
    final /* synthetic */ String l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxnv(dxnz dxnzVar, List list, Map map, dxnq dxnqVar, dxha dxhaVar, evjz evjzVar, int i, dxnj dxnjVar, String str, String str2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dxnzVar;
        this.d = list;
        this.e = map;
        this.f = dxnqVar;
        this.g = dxhaVar;
        this.h = evjzVar;
        this.i = i;
        this.j = dxnjVar;
        this.k = str;
        this.l = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxnv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dxnv dxnvVar;
        long j;
        dxnj dxnjVar;
        String str;
        String str2;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            j = this.a;
            fctl.b(obj);
            dxnvVar = this;
        } else {
            fctl.b(obj);
            dxnz dxnzVar = this.c;
            long epochMilli = dxnzVar.b.f().toEpochMilli();
            List list = this.d;
            Map map = this.e;
            dxnq dxnqVar = this.f;
            dxha dxhaVar = this.g;
            evjz evjzVar = this.h;
            this.a = epochMilli;
            this.b = 1;
            dxnvVar = this;
            obj = dxnzVar.c(list, map, dxnqVar, dxhaVar, epochMilli, evjzVar, dxnvVar);
            if (obj == fcylVar) {
                return fcylVar;
            }
            j = epochMilli;
        }
        dxft dxftVar = (dxft) obj;
        if (dxftVar instanceof dxfx) {
            Map map2 = (Map) ((dxfx) dxftVar).a;
            if (map2.isEmpty()) {
                dxnz dxnzVar2 = dxnvVar.c;
                dxha dxhaVar2 = dxnvVar.g;
                int i = dxnvVar.i;
                dxpd dxpdVarD = dxnzVar2.d(dxhaVar2);
                Object objB = dxnzVar2.c.b();
                objB.getClass();
                dxnjVar = dxnvVar.j;
                str = dxnvVar.k;
                str2 = dxnvVar.l;
                String str3 = (String) objB;
                boolean z = !dxhaVar2.a() && dxhaVar2.b();
                dxnjVar.getClass();
                SharedPreferences.Editor editorPutBoolean = ((SharedPreferences) dxpdVarD.a.b()).edit().putInt("last_successful_registration_request_hash_code", i).putString("last_successful_registration_environment_url", str3).putLong("last_successful_registration_time_ms", j).putBoolean("is_registered_to_unified_fcm_registration", z);
                if (dxnjVar != dxnj.a) {
                    editorPutBoolean.putInt("last_successful_registration_account_type", dxnjVar.f);
                }
                if (str != null) {
                    editorPutBoolean.putString("last_successful_registration_pseudonymous_cookie", str);
                }
                if (str2 != null) {
                    editorPutBoolean.putString("last_successful_fcm_registration_token", str2);
                }
                editorPutBoolean.apply();
            } else {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    if (!((dxft) ((Map.Entry) it.next()).getValue()).i()) {
                        break;
                    }
                }
                dxnz dxnzVar22 = dxnvVar.c;
                dxha dxhaVar22 = dxnvVar.g;
                int i2 = dxnvVar.i;
                dxpd dxpdVarD2 = dxnzVar22.d(dxhaVar22);
                Object objB2 = dxnzVar22.c.b();
                objB2.getClass();
                dxnjVar = dxnvVar.j;
                str = dxnvVar.k;
                str2 = dxnvVar.l;
                String str32 = (String) objB2;
                if (dxhaVar22.a()) {
                    dxnjVar.getClass();
                    SharedPreferences.Editor editorPutBoolean2 = ((SharedPreferences) dxpdVarD2.a.b()).edit().putInt("last_successful_registration_request_hash_code", i2).putString("last_successful_registration_environment_url", str32).putLong("last_successful_registration_time_ms", j).putBoolean("is_registered_to_unified_fcm_registration", z);
                    if (dxnjVar != dxnj.a) {
                    }
                    if (str != null) {
                    }
                    if (str2 != null) {
                    }
                    editorPutBoolean2.apply();
                }
            }
        }
        return dxftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxnv(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, fcxyVar);
    }
}
