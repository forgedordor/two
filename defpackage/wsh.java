package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wsh extends fcyz implements fdat {
    int a;
    final /* synthetic */ wry b;
    final /* synthetic */ wsk c;
    Object d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsh(fcxy fcxyVar, wry wryVar, wsk wskVar) {
        super(2, fcxyVar);
        this.b = wryVar;
        this.c = wskVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wsh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0105 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r13 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00dd, code lost:
    
        if (r13 != r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010b, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0062 -> B:16:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00dd -> B:34:0x00df). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        Collection collection;
        Collection arrayList;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            wry wryVar = this.b;
            evtg evtgVar = wryVar.b;
            evtgVar.getClass();
            if (evtgVar.isEmpty()) {
                evtg evtgVar2 = wryVar.c;
                evtgVar2.getClass();
                ArrayList arrayList2 = new ArrayList();
                it = evtgVar2.iterator();
                collection = arrayList2;
                if (it.hasNext()) {
                }
            } else {
                if (!wryVar.c.isEmpty()) {
                    throw new IllegalStateException("Check failed.");
                }
                arrayList = new ArrayList();
                it2 = evtgVar.iterator();
                if (it2.hasNext()) {
                }
            }
        } else if (i != 1) {
            Object obj2 = this.e;
            Object obj3 = this.d;
            collection = (Collection) this.f;
            fctl.b(obj);
            Object obj4 = obj2;
            it = obj3;
            dltd dltdVar = (dltd) obj;
            vvr vvrVar = null;
            if (dltdVar != null) {
                wrv wrvVar = (wrv) obj4;
                vvrVar = new vvr(dltdVar, new vvq(vuc.a(), (wrvVar.b & 2) != 0 ? Uri.parse(wrvVar.d) : null, (ejxm) null, (fdkf) null, 58));
            }
            if (vvrVar != null) {
                collection.add(vvrVar);
            }
            if (it.hasNext()) {
                return (List) collection;
            }
            wrv wrvVar2 = (wrv) it.next();
            wsk wskVar = this.c;
            dlul dlulVar = wrvVar2.c;
            if (dlulVar == null) {
                dlulVar = dlul.a;
            }
            dlulVar.getClass();
            this.f = collection;
            this.d = it;
            this.e = wrvVar2;
            this.a = 2;
            obj = wskVar.b(dlulVar, this);
            obj4 = wrvVar2;
            it = it;
        } else {
            Object obj5 = this.d;
            arrayList = (Collection) this.f;
            fctl.b(obj);
            Iterator it3 = obj5;
            dltd dltdVar2 = (dltd) obj;
            it2 = it3;
            if (dltdVar2 != null) {
                arrayList.add(dltdVar2);
                it2 = it3;
            }
            if (it2.hasNext()) {
                List list = (List) arrayList;
                ArrayList arrayList3 = new ArrayList(fcva.p(list, 10));
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(new vvr((dltd) it4.next(), new vvq(vuc.a(), (Uri) null, (ejxm) null, (fdkf) null, 62)));
                }
                return arrayList3;
            }
            dlul dlulVar2 = (dlul) it2.next();
            wsk wskVar2 = this.c;
            dlulVar2.getClass();
            this.f = arrayList;
            this.d = it2;
            this.a = 1;
            obj = wskVar2.b(dlulVar2, this);
            it3 = it2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wsh wshVar = new wsh(fcxyVar, this.b, this.c);
        wshVar.f = obj;
        return wshVar;
    }
}
