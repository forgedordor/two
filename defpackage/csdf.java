package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csdf extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ csdg g;
    final /* synthetic */ MessageIdType h;
    final /* synthetic */ String i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csdf(csdg csdgVar, MessageIdType messageIdType, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = csdgVar;
        this.h = messageIdType;
        this.i = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csdf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0037 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
    
        if (r0 != r10) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0101  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [csde] */
    /* JADX WARN: Type inference failed for: r3v6, types: [csde, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00fa -> B:33:0x00fd). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        csch cschVar;
        Object objB2;
        Object obj2;
        ?? r3;
        Closeable closeableG;
        Object obj3;
        Throwable th;
        cscu cscuVar;
        Object objH;
        Iterator it;
        cseu cseuVar;
        csev csevVar;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            cscs cscsVar = (cscs) this.g.e.b();
            MessageIdType messageIdType = this.h;
            this.f = 1;
            objB = cscsVar.b(messageIdType, this);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                ?? r0 = this.a;
                fctl.b(obj);
                cschVar = r0;
                objB2 = obj;
                if (!((Boolean) objB2).booleanValue()) {
                    obj2 = cschVar;
                    it2 = ((Set) this.g.a.b()).iterator();
                    if (it2.hasNext()) {
                    }
                }
                return fctx.a;
            }
            if (i == 3) {
                obj3 = this.e;
                closeableG = (Closeable) this.d;
                r3 = this.c;
                ?? r02 = this.b;
                obj2 = this.a;
                try {
                    fctl.b(obj);
                    objH = obj;
                    it = r02;
                    cscuVar = r3;
                    csdd csddVar = (csdd) objH;
                    fczl.a(closeableG, null);
                    cseuVar = (cseu) this.g.c.b();
                    csevVar = new csev((csch) obj2, csddVar, cscuVar.a(), eoeo.LINK_CLICK, null, false, 48);
                    this.a = obj2;
                    this.b = it;
                    this.c = cscuVar;
                    this.d = csddVar;
                    this.e = null;
                    this.f = 4;
                    if (cseuVar.b(csevVar, this) != fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((csed) ((csdg) obj3).d.b()).b(((csch) obj2).r.a, th, r3.a(), eoeo.LINK_CLICK, 0);
                    fctx fctxVar = fctx.a;
                    fczl.a(closeableG, null);
                    return fctxVar;
                }
            }
            csdd csddVar2 = (csdd) this.d;
            ?? r1 = this.c;
            ?? r2 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            obj2 = obj4;
            cscu cscuVar2 = r1;
            csdb csdbVar = csddVar2.e;
            if (csdbVar != null) {
                ((csda) this.g.b.b()).a((csch) obj2, csdbVar, cscuVar2.a());
            }
            it2 = r2;
            if (it2.hasNext()) {
                r3 = (csde) it2.next();
                closeableG = r3.g();
                String str = this.i;
                csdg csdgVar = this.g;
                try {
                    this.a = obj2;
                    this.b = it2;
                    this.c = r3;
                    this.d = closeableG;
                    this.e = csdgVar;
                    this.f = 3;
                    objH = r3.h((csch) obj2, str, this);
                    it = it2;
                    cscuVar = r3;
                    if (objH != fcylVar) {
                        csdd csddVar3 = (csdd) objH;
                        fczl.a(closeableG, null);
                        cseuVar = (cseu) this.g.c.b();
                        csevVar = new csev((csch) obj2, csddVar3, cscuVar.a(), eoeo.LINK_CLICK, null, false, 48);
                        this.a = obj2;
                        this.b = it;
                        this.c = cscuVar;
                        this.d = csddVar3;
                        this.e = null;
                        this.f = 4;
                        if (cseuVar.b(csevVar, this) != fcylVar) {
                            r2 = it;
                            cscuVar2 = cscuVar;
                            csddVar2 = csddVar3;
                            csdb csdbVar2 = csddVar2.e;
                            if (csdbVar2 != null) {
                            }
                            it2 = r2;
                            if (it2.hasNext()) {
                            }
                        }
                    }
                    return fcylVar;
                } catch (Throwable th3) {
                    th = th3;
                    obj3 = csdgVar;
                    try {
                        ((csed) ((csdg) obj3).d.b()).b(((csch) obj2).r.a, th, r3.a(), eoeo.LINK_CLICK, 0);
                        fctx fctxVar2 = fctx.a;
                        fczl.a(closeableG, null);
                        return fctxVar2;
                    } finally {
                    }
                }
            }
            return fctx.a;
        }
        fctl.b(obj);
        objB = obj;
        csch cschVar2 = (csch) objB;
        if (cschVar2 != null) {
            csek csekVar = (csek) this.g.f.b();
            this.a = cschVar2;
            this.f = 2;
            cschVar = cschVar2;
            objB2 = csek.b(csekVar, cschVar, null, null, null, false, null, null, this, 190);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csdf(this.g, this.h, this.i, fcxyVar);
    }
}
