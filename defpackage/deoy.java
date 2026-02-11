package defpackage;

import com.google.android.gms.wearable.internal.MessageEventParcelable;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class deoy implements Runnable {
    final /* synthetic */ MessageEventParcelable a;
    final /* synthetic */ depg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deoy(depg depgVar, MessageEventParcelable messageEventParcelable) {
        this.a = messageEventParcelable;
        this.b = depgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.k(this.a);
    }
}
