package defpackage;

import java.util.Stack;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgrc extends ThreadLocal {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Object initialValue() {
        return new Stack();
    }
}
