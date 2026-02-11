package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnpl extends fcyz implements fdat {
    int a;
    final /* synthetic */ cnpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnpl(cnpm cnpmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cnpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnpl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d2 A[PHI: r5
      0x00d2: PHI (r5v4 int) = (r5v1 int), (r5v2 int), (r5v3 int) binds: [B:33:0x00d0, B:42:0x00de, B:51:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7 A[PHI: r6
      0x00d7: PHI (r6v4 int) = (r6v1 int), (r6v2 int), (r6v3 int) binds: [B:36:0x00d5, B:45:0x00e2, B:54:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Bundle bundle;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            eiju eijuVarY = this.b.d.y();
            if (eijuVarY != null) {
                this.a = 1;
                obj = fdxs.c(eijuVarY, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                bundle = (Bundle) obj;
            } else {
                bundle = null;
            }
        } else {
            bundle = (Bundle) obj;
        }
        ekrg ekrgVar = cnpm.c;
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/telephony/analytics/DanglingPartsSynclet$sync$1", "invokeSuspend", 42, "DanglingPartsSynclet.kt")).t("danglingMmsPartsStats MMS_PART_FILE_COUNT: ", bundle != null ? new Integer(bundle.getInt("part_file_count")) : "null");
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/telephony/analytics/DanglingPartsSynclet$sync$1", "invokeSuspend", 48, "DanglingPartsSynclet.kt")).t("danglingMmsPartsStats MMS_PART_TABLE_ENTRY_COUNT: ", bundle != null ? new Integer(bundle.getInt("part_table_entry_count")) : "null");
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/telephony/analytics/DanglingPartsSynclet$sync$1", "invokeSuspend", 54, "DanglingPartsSynclet.kt")).t("danglingMmsPartsStats MMS_COULD_BE_DELETED_COUNT: ", bundle != null ? new Integer(bundle.getInt("deleted_count")) : "null");
        if (bundle != null) {
            cnpm cnpmVar = this.b;
            int i2 = bundle.getInt("deleted_count");
            if (i2 > 0 || ((Boolean) ((cczi) cnpm.a.get()).e()).booleanValue()) {
                ellg ellgVar = (ellg) ellh.a.createBuilder();
                ellf ellfVar = ellf.DANGLING_PARTS_EVENT;
                ellgVar.copyOnWrite();
                ellh ellhVar = (ellh) ellgVar.instance;
                ellhVar.j = ellfVar.f11do;
                ellhVar.b |= 1;
                enov enovVar = (enov) enow.a.createBuilder();
                int i3 = 2;
                if (i2 > 0) {
                    int i4 = 3;
                    if (i2 == 1) {
                        i3 = i4;
                    } else {
                        int i5 = 4;
                        if (i2 == 2) {
                            i3 = i5;
                        } else {
                            i3 = 5;
                            if (i2 != 3) {
                                i4 = 6;
                                if (i2 != 4) {
                                    i5 = 7;
                                    if (i2 != 5) {
                                        i3 = 8;
                                        if (i2 != 6) {
                                            i4 = 9;
                                            if (i2 != 7) {
                                                i5 = 10;
                                                if (i2 != 8) {
                                                    i3 = i2 == 9 ? 11 : i2 == 10 ? 12 : i2 < 101 ? 13 : i2 < 1001 ? 103 : 104;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                enovVar.copyOnWrite();
                enow enowVar = (enow) enovVar.instance;
                enowVar.c = i3 - 1;
                enowVar.b = 1 | enowVar.b;
                enow enowVar2 = (enow) enovVar.build();
                ellgVar.copyOnWrite();
                ellh ellhVar2 = (ellh) ellgVar.instance;
                enowVar2.getClass();
                ellhVar2.bH = enowVar2;
                ellhVar2.g |= 2097152;
                ((aill) cnpmVar.e.b()).j(ellgVar);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnpl(this.b, fcxyVar);
    }
}
