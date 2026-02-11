package defpackage;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmvh extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ List d;
    final /* synthetic */ dmvi e;
    final /* synthetic */ dmbr f;
    final /* synthetic */ dmvc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmvh(List list, dmvi dmviVar, dmbr dmbrVar, dmvc dmvcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = list;
        this.e = dmviVar;
        this.f = dmbrVar;
        this.g = dmvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmvh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006a -> B:8:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006d -> B:8:0x0024). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dmvh dmvhVar;
        dnhn dnhnVar;
        Iterator it;
        dojv dojvVar;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            it2 = this.d.iterator();
        } else if (i != 1) {
            Object obj2 = this.a;
            fctl.b(obj);
            it2 = obj2;
        } else {
            Object obj3 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            dnhnVar = obj3;
            it = obj4;
            dmvhVar = this;
            dojvVar = !(obj instanceof dojv) ? (dojv) obj : null;
            if (dojvVar == null) {
                dmvc dmvcVar = dmvhVar.g;
                dmvhVar.a = it;
                dmvhVar.b = null;
                dmvhVar.c = 2;
                it2 = it;
                if (dmvcVar.a(dojvVar, dnhnVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            ekrd ekrdVar = (ekrd) dmvi.a.i();
            ekrdVar.Z(eksk.MEDIUM);
            ((ekrd) ekrdVar.h("com/google/android/libraries/compose/cameragallery/ui/gallery/GalleryUiAdapter$handleGallerySelection$1", "invokeSuspend", 187, "GalleryUiAdapter.kt")).q("System content picker media was not resolved as local visual media.");
            it2 = it;
        }
        if (!it2.hasNext()) {
            fcti fctiVar = (fcti) it2.next();
            Uri uri = (Uri) fctiVar.a;
            dnhn dnhnVar2 = (dnhn) fctiVar.b;
            dmvi dmviVar = this.e;
            dmbr dmbrVar = this.f;
            this.a = it2;
            this.b = dnhnVar2;
            this.c = 1;
            dmvhVar = this;
            Object objC = dmviVar.c.c(uri, dmbrVar, true, dlur.a, dmvhVar);
            if (objC != fcylVar) {
                dnhnVar = dnhnVar2;
                obj = objC;
                it = it2;
                if (!(obj instanceof dojv)) {
                }
                if (dojvVar == null) {
                }
                if (!it2.hasNext()) {
                    return fctx.a;
                }
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmvh(this.d, this.e, this.f, this.g, fcxyVar);
    }
}
