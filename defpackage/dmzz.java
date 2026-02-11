package defpackage;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmzz extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ List f;
    final /* synthetic */ dnau g;
    final /* synthetic */ List h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmzz(List list, dnau dnauVar, List list2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = list;
        this.g = dnauVar;
        this.h = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmzz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE]}, finally: {[MOVE, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:33:0x009d) to fix multi-entry loop: BACK_EDGE: B:33:0x009d -> B:30:0x0098 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0098 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [dlvd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0093 -> B:29:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bd -> B:14:0x003f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        ?? r1;
        Object obj2;
        Iterator it2;
        Object objA;
        List list;
        Object objD;
        dmzz dmzzVar = this;
        fcyl fcylVar = fcyl.a;
        int i = dmzzVar.e;
        try {
            if (i == 0) {
                fctl.b(obj);
                it = dmzzVar.f.iterator();
                if (!it.hasNext()) {
                }
            } else if (i != 1) {
                ?? r0 = dmzzVar.d;
                r1 = dmzzVar.c;
                Object obj3 = dmzzVar.b;
                ?? r3 = dmzzVar.a;
                try {
                    fctl.b(obj);
                    list = r0;
                    objD = obj;
                    r1 = r1;
                    r3 = r3;
                } catch (Exception e) {
                    ((ekrd) dnau.a.i().h("com/google/android/libraries/compose/cameragallery/ui/screen/CameraGalleryScreen$addMediaSelectedInSystemPickerLauncherToAttachments$2", "invokeSuspend", 411, "CameraGalleryScreen.kt")).D("Failed to add uri: %s as an attachment. Error: %s", obj3, e);
                }
                list.add(objD);
                it = r3;
                fczl.a(r1, null);
                dmzzVar = this;
                if (!it.hasNext()) {
                    Uri uri = (Uri) it.next();
                    dnau dnauVar = dmzzVar.g;
                    dmzzVar.a = it;
                    dmzzVar.b = uri;
                    dmzzVar.c = null;
                    dmzzVar.d = null;
                    dmzzVar.e = 1;
                    ekrg ekrgVar = dnau.a;
                    dlvl dlvlVar = dnauVar.ay;
                    if (dlvlVar == null) {
                        fdbq.c("metadataCursorFactory");
                        dlvlVar = null;
                    }
                    objA = dlvlVar.a(uri, dlvb.a, dmzzVar);
                    if (objA != fcylVar) {
                        it2 = it;
                        obj2 = uri;
                        r1 = (dlvd) objA;
                        if (r1 == 0) {
                            list = dmzzVar.h;
                            try {
                            } catch (Exception e2) {
                                r3 = it2;
                                ((ekrd) dnau.a.i().h("com/google/android/libraries/compose/cameragallery/ui/screen/CameraGalleryScreen$addMediaSelectedInSystemPickerLauncherToAttachments$2", "invokeSuspend", 411, "CameraGalleryScreen.kt")).D("Failed to add uri: %s as an attachment. Error: %s", obj2, e2);
                            }
                            dolm dolmVarR = dmzzVar.g.r();
                            dmbr dmbrVar = dmbr.a;
                            dmzzVar.a = it2;
                            dmzzVar.b = obj2;
                            dmzzVar.c = r1;
                            dmzzVar.d = list;
                            dmzzVar.e = 2;
                            objD = dolm.d(dolmVarR, r1, (Uri) obj2, null, dmbrVar, true, dmzzVar);
                            if (objD != fcylVar) {
                                r3 = it2;
                                obj3 = obj2;
                                r1 = r1;
                                list.add(objD);
                                it = r3;
                                fczl.a(r1, null);
                                dmzzVar = this;
                                if (!it.hasNext()) {
                                    return fctx.a;
                                }
                            }
                        } else {
                            ((ekrd) dnau.a.i().h("com/google/android/libraries/compose/cameragallery/ui/screen/CameraGalleryScreen$addMediaSelectedInSystemPickerLauncherToAttachments$2", "invokeSuspend", 413, "CameraGalleryScreen.kt")).t("No cursor for selected columns at uri: %s", obj2);
                            dmzzVar = this;
                            it = it2;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                    return fcylVar;
                }
            } else {
                Object obj4 = dmzzVar.b;
                ?? r12 = dmzzVar.a;
                fctl.b(obj);
                objA = obj;
                obj2 = obj4;
                it2 = r12;
                r1 = (dlvd) objA;
                if (r1 == 0) {
                }
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmzz(this.f, this.g, this.h, fcxyVar);
    }
}
