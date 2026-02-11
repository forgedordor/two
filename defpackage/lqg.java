package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lqg {
    public final lps a;
    private final lqn b;
    private lpt c;
    private final boolean d;
    private final int[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lqg(lqn lqnVar, lps lpsVar, lpt lptVar, boolean z, int[] iArr, Set set) {
        this.a = lpsVar;
        this.b = lqnVar;
        this.c = lptVar;
        this.d = z;
        this.e = iArr;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            String str = new String(iArr2, 0, iArr2.length);
            a(str, 0, str.length(), 1, true, new lqe(str));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(Editable editable, KeyEvent keyEvent, boolean z) {
        lqh[] lqhVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (!e(selectionStart, selectionEnd) && (lqhVarArr = (lqh[]) editable.getSpans(selectionStart, selectionEnd, lqh.class)) != null && (lqhVarArr.length) > 0) {
                for (lqh lqhVar : lqhVarArr) {
                    int spanStart = editable.getSpanStart(lqhVar);
                    int spanEnd = editable.getSpanEnd(lqhVar);
                    if (z) {
                        if (spanStart != selectionStart) {
                            if (selectionStart <= spanStart || selectionStart >= spanEnd) {
                            }
                        }
                    } else if (spanEnd != selectionStart) {
                    }
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007c, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009c A[EDGE_INSN: B:90:0x009c->B:63:0x009c BREAK  A[LOOP:2: B:44:0x006a->B:54:0x007f], EDGE_INSN: B:91:0x009c->B:63:0x009c BREAK  A[LOOP:2: B:44:0x006a->B:54:0x007f, LOOP_LABEL: LOOP:2: B:44:0x006a->B:54:0x007f]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x009f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (!e(selectionStart, selectionEnd)) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart < 0 || length < selectionStart || iMax < 0) {
                        selectionStart = -1;
                        int iMax2 = Math.max(i2, 0);
                        iMin = editable.length();
                        if (selectionEnd >= 0 || iMin < selectionEnd || iMax2 < 0) {
                            iMin = -1;
                            if (selectionStart != -1 && iMin != -1) {
                            }
                        } else {
                            loop2: while (true) {
                                boolean z2 = false;
                                while (true) {
                                    if (iMax2 == 0) {
                                        iMin = selectionEnd;
                                        break loop2;
                                    }
                                    if (selectionEnd >= iMin) {
                                        if (z2) {
                                            break;
                                        }
                                    } else {
                                        char cCharAt = editable.charAt(selectionEnd);
                                        if (z2) {
                                            break;
                                        }
                                        if (!Character.isSurrogate(cCharAt)) {
                                            selectionEnd++;
                                            iMax2--;
                                        } else {
                                            if (Character.isLowSurrogate(cCharAt)) {
                                                break loop2;
                                            }
                                            selectionEnd++;
                                            z2 = true;
                                        }
                                    }
                                }
                                selectionEnd++;
                                iMax2--;
                            }
                            iMin = -1;
                            if (selectionStart != -1) {
                            }
                        }
                    } else {
                        loop0: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char cCharAt2 = editable.charAt(selectionStart);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(cCharAt2)) {
                                        iMax--;
                                    } else {
                                        if (Character.isHighSurrogate(cCharAt2)) {
                                            break loop0;
                                        }
                                        z3 = true;
                                    }
                                } else {
                                    if (z3) {
                                        break loop0;
                                    }
                                    selectionStart = 0;
                                }
                            }
                            iMax--;
                        }
                        selectionStart = -1;
                        int iMax22 = Math.max(i2, 0);
                        iMin = editable.length();
                        if (selectionEnd >= 0) {
                            iMin = -1;
                            if (selectionStart != -1) {
                            }
                        }
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                lqh[] lqhVarArr = (lqh[]) editable.getSpans(selectionStart, iMin, lqh.class);
                if (lqhVarArr != null && (lqhVarArr.length) > 0) {
                    for (lqh lqhVar : lqhVarArr) {
                        int spanStart = editable.getSpanStart(lqhVar);
                        int spanEnd = editable.getSpanEnd(lqhVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    inputConnection.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    inputConnection.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean d(CharSequence charSequence, int i, int i2, lqq lqqVar) {
        if (lqqVar.c() == 0) {
            lpt lptVar = this.c;
            lqv lqvVarF = lqqVar.f();
            int iB = lqvVarF.b(8);
            if (iB != 0) {
                lqvVarF.b.getShort(iB + lqvVarF.a);
            }
            ThreadLocal threadLocal = lpo.a;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ((lpo) lptVar).b;
            String string = sb.toString();
            int i3 = kzd.a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i4 = lqqVar.c & 4;
            lqqVar.c = zHasGlyph ? i4 | 2 : i4 | 1;
        }
        return lqqVar.c() == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean e(int i, int i2) {
        return i == -1 || i2 == -1 || i != i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(CharSequence charSequence, int i, int i2, int i3, boolean z, lqc lqcVar) {
        int iCharCount;
        char c;
        lqf lqfVar = new lqf(this.b.c, this.d, this.e);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        boolean zB = true;
        int i4 = 0;
        int iCharCount2 = i;
        loop0: while (true) {
            iCharCount = iCharCount2;
            while (iCharCount2 < i2 && i4 < i3 && zB) {
                lqm lqmVarA = lqfVar.b.a(iCodePointAt);
                if (lqfVar.a == 2) {
                    if (lqmVarA != null) {
                        lqfVar.b = lqmVarA;
                        lqfVar.e++;
                    } else {
                        if (iCodePointAt == 65038) {
                            lqfVar.e();
                        } else if (!lqf.c(iCodePointAt)) {
                            lqm lqmVar = lqfVar.b;
                            if (lqmVar.a != null) {
                                c = 3;
                                if (lqfVar.e != 1) {
                                    lqfVar.c = lqmVar;
                                    lqfVar.e();
                                } else if (lqfVar.d()) {
                                    lqfVar.c = lqfVar.b;
                                    lqfVar.e();
                                } else {
                                    lqfVar.e();
                                }
                            } else {
                                lqfVar.e();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (lqmVarA == null) {
                    lqfVar.e();
                    c = 1;
                } else {
                    lqfVar.a = 2;
                    lqfVar.b = lqmVarA;
                    lqfVar.e = 1;
                    c = 2;
                }
                lqfVar.d = iCodePointAt;
                if (c == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    iCharCount2 = iCharCount;
                } else if (c == 2) {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                } else if (z || !d(charSequence, iCharCount, iCharCount2, lqfVar.b())) {
                    i4++;
                    zB = lqcVar.b(charSequence, iCharCount, iCharCount2, lqfVar.b());
                }
            }
            break loop0;
        }
        if (lqfVar.a == 2 && lqfVar.b.a != null && ((lqfVar.e > 1 || lqfVar.d()) && i4 < i3 && zB && (z || !d(charSequence, iCharCount, iCharCount2, lqfVar.a())))) {
            lqcVar.b(charSequence, iCharCount, iCharCount2, lqfVar.a());
        }
        return lqcVar.a();
    }
}
