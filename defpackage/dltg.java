package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dltg extends fcyy implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ Class e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dltg(Class cls, fcxy fcxyVar) {
        super(fcxyVar);
        this.e = cls;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dltg) c((fdex) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        r9.f = r7;
        r9.a = r6;
        r9.b = r5;
        r9.c = r1;
        r9.d = 1;
        r5 = r5;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if (r7.a(r1, r9) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c8, code lost:
    
        if (r7.a(defpackage.dltd.class, r9) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:14:0x0061). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdex fdexVar;
        fcuq fcuqVar;
        Set setC;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            fdex fdexVar2 = (fdex) this.f;
            fcuq fcuqVar2 = new fcuq();
            fcuqVar2.add(this.e);
            fdexVar = fdexVar2;
            fcuqVar = fcuqVar2;
            setC = fcwm.c(dltd.class);
            while (true) {
                if (fcuqVar.isEmpty()) {
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.a;
        fdexVar = (fdex) this.f;
        fctl.b(obj);
        final Set set = obj3;
        fcuq fcuqVar3 = obj4;
        set.add(obj2);
        Class cls = (Class) obj2;
        fcux fcuxVar = new fcux(new Class[]{cls.getSuperclass()});
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        fcva.y(fcuqVar3, new fdfk(fdey.j(new fdeq(fdey.i(new fdes(new fcux(new fdev[]{fcuxVar, fcva.ax(fcur.c(interfaces))}), new fdap() { // from class: fdfe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj5) {
                fdev fdevVar = (fdev) obj5;
                fdevVar.getClass();
                return fdevVar.a();
            }
        })), true, new fdap() { // from class: dlte
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj5) {
                Class cls2 = (Class) obj5;
                boolean z = false;
                if (dltd.class.isAssignableFrom(cls2) && !fcva.az(set, cls2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }), new fdap() { // from class: dltf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj5) {
                return ((Class) obj5).asSubclass(dltd.class);
            }
        })));
        setC = set;
        fcuqVar = fcuqVar3;
        while (true) {
            if (fcuqVar.isEmpty()) {
                obj2 = (Class) fcuqVar.removeFirst();
                if (!setC.contains(obj2)) {
                    break;
                }
            } else {
                this.f = null;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = 2;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dltg dltgVar = new dltg(this.e, fcxyVar);
        dltgVar.f = obj;
        return dltgVar;
    }
}
