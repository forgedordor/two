package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
final class owt extends CancellationException {
    public final owz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public owt(owz owzVar) {
        super("Cancelled isolated runner");
        this.a = owzVar;
    }
}
