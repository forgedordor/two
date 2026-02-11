package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlxt {
    public final dmai a;
    private final Set b;
    private final dlzq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlxt(dmai dmaiVar, Set set, dlzq dlzqVar) {
        this.a = dmaiVar;
        this.b = set;
        this.c = dlzqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r7.b(r0) != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r7.b(r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dlxq dlxqVar;
        Iterator it;
        if (fcxyVar instanceof dlxq) {
            dlxqVar = (dlxq) fcxyVar;
            int i = dlxqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlxqVar.d = i - Integer.MIN_VALUE;
            } else {
                dlxqVar = new dlxq(this, fcxyVar);
            }
        }
        Object obj = dlxqVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlxqVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            dmai dmaiVar = this.a;
            dlxqVar.d = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                Object obj2 = dlxqVar.a;
                fctl.b(obj);
                it = obj2;
                while (true) {
                    if (it.hasNext()) {
                        dlzq dlzqVar = this.c;
                        dlxqVar.a = null;
                        dlxqVar.d = 3;
                    } else {
                        dlym dlymVar = (dlym) it.next();
                        dlxqVar.a = it;
                        dlxqVar.d = 2;
                        if (dlymVar.b(dlxqVar) == fcylVar) {
                            break;
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r7.c(r0) != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r7.c(r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlxr dlxrVar;
        Iterator it;
        if (fcxyVar instanceof dlxr) {
            dlxrVar = (dlxr) fcxyVar;
            int i = dlxrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlxrVar.d = i - Integer.MIN_VALUE;
            } else {
                dlxrVar = new dlxr(this, fcxyVar);
            }
        }
        Object obj = dlxrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlxrVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            dmai dmaiVar = this.a;
            dlxrVar.d = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                Object obj2 = dlxrVar.a;
                fctl.b(obj);
                it = obj2;
                while (true) {
                    if (it.hasNext()) {
                        dlzq dlzqVar = this.c;
                        dlxrVar.a = null;
                        dlxrVar.d = 3;
                    } else {
                        dlym dlymVar = (dlym) it.next();
                        dlxrVar.a = it;
                        dlxrVar.d = 2;
                        if (dlymVar.c(dlxrVar) == fcylVar) {
                            break;
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r7.d(r0) != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if (r7.d(r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dlxs dlxsVar;
        Iterator it;
        if (fcxyVar instanceof dlxs) {
            dlxsVar = (dlxs) fcxyVar;
            int i = dlxsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlxsVar.d = i - Integer.MIN_VALUE;
            } else {
                dlxsVar = new dlxs(this, fcxyVar);
            }
        }
        Object obj = dlxsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlxsVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            dlzq dlzqVar = this.c;
            dlxsVar.d = 1;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                Object obj2 = dlxsVar.a;
                fctl.b(obj);
                it = obj2;
                while (true) {
                    if (it.hasNext()) {
                        dmai dmaiVar = this.a;
                        dlxsVar.a = null;
                        dlxsVar.d = 3;
                    } else {
                        dlym dlymVar = (dlym) it.next();
                        dlxsVar.a = it;
                        dlxsVar.d = 2;
                        if (dlymVar.d(dlxsVar) == fcylVar) {
                            break;
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return fcylVar;
    }
}
