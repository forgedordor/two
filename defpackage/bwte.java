package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwte extends bwtg {
    public final MessageCoreData a;
    private final bwtu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwte(MessageCoreData messageCoreData) {
        this.a = messageCoreData;
        fctc fctcVar = bwtu.a;
        int iK = messageCoreData.k();
        bwtu bwtuVar = (bwtu) ((Map) bwtu.a.a()).get(Integer.valueOf(iK));
        if (bwtuVar == null) {
            throw new IllegalArgumentException(a.g(iK, "Invalid protocol change tombstone status code "));
        }
        this.b = bwtuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwtg
    public final MessageCoreData a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwtg
    public final bwsn b() {
        return this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bwte) && fdbq.f(this.a, ((bwte) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ProtocolSwitchTombstone(message=" + this.a + ")";
    }
}
