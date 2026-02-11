package defpackage;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kax implements hsf {
    public final kci a;
    public boolean b = true;
    private final List c;
    private final kcr d;
    private final kbb e;
    private final fdap f;
    private final hox g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kax(List list, Object obj, kcr kcrVar, kbb kbbVar, fdap fdapVar, kci kciVar) {
        this.c = list;
        this.d = kcrVar;
        this.e = kbbVar;
        this.f = fdapVar;
        this.a = kciVar;
        this.g = new hpl(obj, hsi.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hsf
    public final Object a() {
        return this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
    
        if (defpackage.fdnh.a(r0) != r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x002e, B:23:0x0057, B:25:0x0067, B:30:0x0084, B:33:0x00b0, B:18:0x0043, B:21:0x004d), top: B:44:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x002e, B:23:0x0057, B:25:0x0067, B:30:0x0084, B:33:0x00b0, B:18:0x0043, B:21:0x004d), top: B:44:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0 A[Catch: all -> 0x00c2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:13:0x002e, B:23:0x0057, B:25:0x0067, B:30:0x0084, B:33:0x00b0, B:18:0x0043, B:21:0x004d), top: B:44:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:39:0x00c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00be -> B:39:0x00c4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        kat katVar;
        int size;
        List list;
        int i;
        kbh kbhVar;
        List list2;
        if (fcxyVar instanceof kat) {
            katVar = (kat) fcxyVar;
            int i2 = katVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                katVar.g = i2 - Integer.MIN_VALUE;
            } else {
                katVar = new kat(this, fcxyVar);
            }
        }
        Object obj = katVar.e;
        fcyl fcylVar = fcyl.a;
        int i3 = katVar.g;
        try {
            if (i3 == 0) {
                fctl.b(obj);
                List list3 = this.c;
                size = list3.size();
                list = list3;
                i = 0;
                if (i < size) {
                }
            } else if (i3 == 1) {
                size = katVar.d;
                i = katVar.c;
                Object obj2 = katVar.b;
                Object obj3 = katVar.a;
                fctl.b(obj);
                kbhVar = obj2;
                list2 = obj3;
                if (obj == null) {
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                size = katVar.d;
                i = katVar.c;
                Object obj4 = katVar.a;
                fctl.b(obj);
                List list4 = obj4;
                i++;
                list = list4;
                if (i < size) {
                    kbh kbhVar2 = (kbh) list.get(i);
                    list4 = list;
                    if (kbv.a(kbhVar2.a(), 2)) {
                        kbb kbbVar = this.e;
                        kau kauVar = new kau(this, kbhVar2, null);
                        katVar.a = list;
                        katVar.b = kbhVar2;
                        katVar.c = i;
                        katVar.d = size;
                        katVar.g = 1;
                        Object objB = kbbVar.b(kbhVar2, kauVar, katVar);
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                        kbhVar = kbhVar2;
                        obj = objB;
                        list2 = list;
                        if (obj == null) {
                            kcr kcrVar = this.d;
                            this.g.b(kby.a(kcrVar.d, obj, kbhVar, kcrVar.b, kcrVar.c));
                            fctx fctxVar = fctx.a;
                            boolean zH = fdlw.h(katVar.u());
                            this.b = false;
                            this.f.invoke(new kcv(a(), zH));
                            return fctxVar;
                        }
                        katVar.a = list2;
                        katVar.b = null;
                        katVar.c = i;
                        katVar.d = size;
                        katVar.g = 2;
                        list4 = list2;
                    }
                    i++;
                    list = list4;
                    if (i < size) {
                        boolean zH2 = fdlw.h(katVar.u());
                        this.b = false;
                        this.f.invoke(new kcv(a(), zH2));
                        return fctx.a;
                    }
                }
            }
        } catch (Throwable th) {
            boolean zH3 = fdlw.h(katVar.u());
            this.b = false;
            this.f.invoke(new kcv(a(), zH3));
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(kbh kbhVar, fcxy fcxyVar) {
        kav kavVar;
        if (fcxyVar instanceof kav) {
            kavVar = (kav) fcxyVar;
            int i = kavVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kavVar.d = i - Integer.MIN_VALUE;
            } else {
                kavVar = new kav(this, fcxyVar);
            }
        }
        Object obj = kavVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = kavVar.d;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = kavVar.a;
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            kaw kawVar = new kaw(this, kbhVar, null);
            kavVar.a = kbhVar;
            kavVar.d = 1;
            Object objC = fdna.c(15000L, kawVar, kavVar);
            return objC == fcylVar ? fcylVar : objC;
        } catch (CancellationException e) {
            if (!fdlw.h(kavVar.u())) {
                throw e;
            }
            return null;
        } catch (Exception e2) {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) kavVar.u().get(CoroutineExceptionHandler.c);
            if (coroutineExceptionHandler != null) {
                fcyh fcyhVarU = kavVar.u();
                Objects.toString(kbhVar);
                coroutineExceptionHandler.handleException(fcyhVarU, new IllegalStateException("Unable to load font ".concat(String.valueOf(kbhVar)), e2));
                return null;
            }
            return null;
        }
    }
}
