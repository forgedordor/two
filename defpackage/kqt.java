package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kqt extends kqo implements Iterable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kqt(char[] cArr) {
        super(cArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX DEBUG: Method merged with bridge method: f()Lkqo; */
    /* JADX DEBUG: Method merged with bridge method: g()Lkqp; */
    @Override // defpackage.kqo, defpackage.kqp
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public final kqt clone() {
        return (kqt) super.clone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator<kqq> iterator() {
        return new kqs(this);
    }
}
