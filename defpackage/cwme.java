package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwme {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwme(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        this.a = fcsuVar;
        fcsuVar2.getClass();
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cwmd a(MessageIdType messageIdType) {
        cpga cpgaVar = (cpga) this.a.b();
        cpgaVar.getClass();
        alrj alrjVar = (alrj) this.b.b();
        alrjVar.getClass();
        messageIdType.getClass();
        return new cwmd(cpgaVar, alrjVar, messageIdType);
    }
}
