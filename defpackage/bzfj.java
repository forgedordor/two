package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzfj extends fcyz implements fdat {
    int a;
    final /* synthetic */ fcuq b;
    final /* synthetic */ fdau c;
    final /* synthetic */ Map d;
    Object e;
    Object f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzfj(fcxy fcxyVar, fcuq fcuqVar, fdau fdauVar, Map map) {
        super(2, fcxyVar);
        this.b = fcuqVar;
        this.c = fdauVar;
        this.d = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzfj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.util.Map */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.util.Map */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:15:0x0042). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        LinkedHashMap linkedHashMap;
        fcuq fcuqVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            Object obj2 = this.f;
            Object objRemoveFirst = this.e;
            Map map = (Map) this.g;
            try {
                fctl.b(obj);
                LinkedHashMap linkedHashMap2 = obj2;
                try {
                    linkedHashMap2.put(objRemoveFirst, obj);
                    fcuqVar = this.b;
                    synchronized (fcuqVar) {
                        objRemoveFirst = fcuqVar.removeFirst();
                    }
                    fdau fdauVar = this.c;
                    Object obj3 = this.d.get(objRemoveFirst);
                    obj3.getClass();
                    this.g = linkedHashMap;
                    this.e = objRemoveFirst;
                    this.f = linkedHashMap;
                    this.a = 1;
                    obj = fdauVar.a(objRemoveFirst, obj3, this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    map = linkedHashMap;
                    linkedHashMap2 = linkedHashMap;
                    linkedHashMap2.put(objRemoveFirst, obj);
                    linkedHashMap = map;
                    fcuqVar = this.b;
                    synchronized (fcuqVar) {
                    }
                } catch (NoSuchElementException unused) {
                    map = linkedHashMap;
                    return fcwa.l(map);
                }
                linkedHashMap = map;
            } catch (NoSuchElementException unused2) {
                return fcwa.l(map);
            }
        } else {
            fctl.b(obj);
            linkedHashMap = new LinkedHashMap();
            fcuqVar = this.b;
            synchronized (fcuqVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bzfj bzfjVar = new bzfj(fcxyVar, this.b, this.c, this.d);
        bzfjVar.g = obj;
        return bzfjVar;
    }
}
