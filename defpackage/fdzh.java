package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdzh {
    private static final StackTraceElement a;
    private static final String b;
    private static final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Object objA;
        Object objA2;
        Exception exc = new Exception();
        String simpleName = a.class.getSimpleName();
        simpleName.getClass();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        a = new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objA = Class.forName("fcyt").getCanonicalName();
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        if (fctk.c(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        b = (String) objA;
        try {
            objA2 = Class.forName("fdzh").getCanonicalName();
        } catch (Throwable th2) {
            objA2 = fctl.a(th2);
        }
        if (fctk.c(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        c = (String) objA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Throwable a(Throwable th, fcyw fcywVar) {
        fcti fctiVar;
        Throwable cause = th.getCause();
        int i = 0;
        if (cause != null) {
            if (fdbq.f(cause.getClass(), th.getClass())) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                int length = stackTrace.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        fctiVar = new fcti(th, new StackTraceElement[0]);
                        break;
                    }
                    if (d(stackTrace[i2])) {
                        fctiVar = new fcti(cause, stackTrace);
                        break;
                    }
                    i2++;
                }
            } else {
                fctiVar = new fcti(th, new StackTraceElement[0]);
            }
        }
        Object obj = fctiVar.b;
        Throwable th2 = (Throwable) fctiVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj;
        Throwable thA = fdyn.a(th2);
        if (thA != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            fcywVar.dK();
            do {
                if (true != (fcywVar instanceof fcyw)) {
                    fcywVar = null;
                }
                if (fcywVar == null) {
                    break;
                }
                fcywVar = fcywVar.dJ();
            } while (fcywVar != null);
            if (!arrayDeque.isEmpty()) {
                if (th2 != th) {
                    int length2 = stackTraceElementArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            i3 = -1;
                            break;
                        }
                        if (d(stackTraceElementArr[i3])) {
                            break;
                        }
                        i3++;
                    }
                    int i4 = i3 + 1;
                    int length3 = stackTraceElementArr.length - 1;
                    if (i4 <= length3) {
                        while (true) {
                            StackTraceElement stackTraceElement = stackTraceElementArr[length3];
                            StackTraceElement stackTraceElement2 = (StackTraceElement) arrayDeque.getLast();
                            if (stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && fdbq.f(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && fdbq.f(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && fdbq.f(stackTraceElement.getClassName(), stackTraceElement2.getClassName())) {
                                arrayDeque.removeLast();
                            }
                            arrayDeque.addFirst(stackTraceElementArr[length3]);
                            if (length3 == i4) {
                                break;
                            }
                            length3--;
                        }
                    }
                }
                arrayDeque.addFirst(a);
                StackTraceElement[] stackTrace2 = th2.getStackTrace();
                int iE = e(stackTrace2, b);
                if (iE == -1) {
                    thA.setStackTrace((StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]));
                    return thA;
                }
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[arrayDeque.size() + iE];
                for (int i5 = 0; i5 < iE; i5++) {
                    stackTraceElementArr2[i5] = stackTrace2[i5];
                }
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    stackTraceElementArr2[i + iE] = (StackTraceElement) it.next();
                    i++;
                }
                thA.setStackTrace(stackTraceElementArr2);
                return thA;
            }
        }
        return th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Throwable b(Throwable th) {
        Throwable thA;
        if (!fdkb.b || (thA = fdyn.a(th)) == null) {
            return th;
        }
        StackTraceElement[] stackTrace = thA.getStackTrace();
        int length = stackTrace.length;
        int i = length - 1;
        if (i >= 0) {
            while (true) {
                int i2 = i - 1;
                if (fdbq.f(c, stackTrace[i].getClassName())) {
                    break;
                }
                if (i2 < 0) {
                    break;
                }
                i = i2;
            }
            i = -1;
        } else {
            i = -1;
        }
        int iE = e(stackTrace, b);
        int i3 = 0;
        int i4 = (length - i) - (iE == -1 ? 0 : length - iE);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i4];
        while (i3 < i4) {
            stackTraceElementArr[i3] = i3 == 0 ? a : stackTrace[((i + 1) + i3) - 1];
            i3++;
        }
        thA.setStackTrace(stackTraceElementArr);
        return thA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Throwable c(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            if (fdbq.f(cause.getClass(), th.getClass())) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (d(stackTraceElement)) {
                        return cause;
                    }
                }
            }
        }
        return th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(StackTraceElement stackTraceElement) {
        return fdgn.t(stackTraceElement.getClassName(), "_COROUTINE");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int e(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (fdbq.f(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }
}
