package defpackage;

import java.util.ArrayDeque;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwzn extends ThreadLocal {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        return new ArrayDeque();
    }
}
