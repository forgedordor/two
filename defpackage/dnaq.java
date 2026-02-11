package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnaq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    final /* synthetic */ dnau g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnaq(dnau dnauVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = dnauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnaq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0098, code lost:
    
        if (r1.e(r2, r7) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005e -> B:13:0x005f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        ArrayList arrayList;
        Object obj2;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.f;
        if (i2 == 0) {
            fctl.b(obj);
            dnau dnauVar = this.g;
            ekrg ekrgVar = dnau.a;
            List listAW = dnauVar.aW();
            ArrayList arrayList2 = new ArrayList(fcva.p(listAW, 10));
            it = listAW.iterator();
            arrayList = arrayList2;
            obj2 = dnauVar;
            if (it.hasNext()) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            i = this.e;
            fctl.b(obj);
            if (i == 0) {
                dnau dnauVar2 = this.g;
                ekrg ekrgVar2 = dnau.a;
                dnauVar2.be();
            } else {
                final dnau dnauVar3 = this.g;
                ekrg ekrgVar3 = dnau.a;
                dnauVar3.bj(R.string.read_media_storage_permission_description, null, R.string.see_gallery, dnauVar3.bA().a("CameraGalleryScreen.PermissionsButton#onClick", new View.OnClickListener() { // from class: dmzg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        dnau dnauVar4 = dnauVar3;
                        fdil.d(dnauVar4.bH(), null, null, new dnae(dnauVar4, null), 3);
                    }
                }));
                dnauVar3.bS();
            }
            return fctx.a;
        }
        ?? r1 = this.d;
        ?? r4 = this.c;
        ?? r5 = this.b;
        obj2 = this.a;
        fctl.b(obj);
        ArrayList arrayList3 = r1;
        Iterator it2 = r4;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        arrayList3.add(bool);
        arrayList = r5;
        it = it2;
        if (it.hasNext()) {
            dngy dngyVar = (dngy) it.next();
            dnhb dnhbVarQ = ((dnau) obj2).q();
            this.a = obj2;
            this.b = arrayList;
            this.c = it;
            this.d = arrayList;
            this.f = 1;
            obj = dnhbVarQ.e(dngyVar, this);
            if (obj != fcylVar) {
                r5 = arrayList;
                arrayList3 = arrayList;
                it2 = it;
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                arrayList3.add(bool2);
                arrayList = r5;
                it = it2;
                if (it.hasNext()) {
                    int i3 = !arrayList.contains(false) ? 1 : 0;
                    dnau dnauVar4 = this.g;
                    ekrg ekrgVar4 = dnau.a;
                    if (((dmyw) dnauVar4.bC()).e != null) {
                        dnhb dnhbVarQ2 = dnauVar4.q();
                        dngy dngyVar2 = dngy.a;
                        this.a = null;
                        this.b = null;
                        this.c = null;
                        this.d = null;
                        this.e = i3;
                        this.f = 2;
                    }
                    i = i3;
                    if (i == 0) {
                    }
                    return fctx.a;
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnaq(this.g, fcxyVar);
    }
}
