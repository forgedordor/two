package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdmx extends CancellationException implements fdjj {
    public final transient fdlr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdmx(String str) {
        this(str, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjj
    public final /* bridge */ /* synthetic */ Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        fdmx fdmxVar = new fdmx(message, this.a);
        fdmxVar.initCause(this);
        return fdmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fdmx(String str, fdlr fdlrVar) {
        super(str);
        this.a = fdlrVar;
    }
}
