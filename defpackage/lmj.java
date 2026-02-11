package defpackage;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lmj {
    public final evuh a;
    private final evrr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lmj(evuh evuhVar, evrr evrrVar) {
        evrrVar.getClass();
        this.a = evuhVar;
        this.b = evrrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(InputStream inputStream) throws ljr {
        try {
            Object objK = this.a.getParserForType().k(inputStream, this.b);
            objK.getClass();
            return objK;
        } catch (evtj e) {
            throw new ljr(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lmj(evuh evuhVar) {
        this(evuhVar, evrr.a);
        evrr evrrVar = evrr.a;
        evuq evuqVar = evuq.a;
    }
}
