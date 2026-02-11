package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpa {
    public final String a;
    public final MessageIdType b;
    public final evxw c;
    public final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpa() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zpa)) {
            return false;
        }
        zpa zpaVar = (zpa) obj;
        return fdbq.f(this.a, zpaVar.a) && fdbq.f(this.b, zpaVar.b) && fdbq.f(this.c, zpaVar.c) && fdbq.f(this.d, zpaVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        MessageIdType messageIdType = this.b;
        int iHashCode2 = messageIdType == null ? 0 : messageIdType.hashCode();
        int i = iHashCode * 31;
        evxw evxwVar = this.c;
        int iHashCode3 = (((i + iHashCode2) * 31) + (evxwVar == null ? 0 : evxwVar.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EffectInfo(suggestionId=" + this.a + ", messageId=" + this.b + ", effect=" + this.c + ", effectLabel=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public zpa(String str, MessageIdType messageIdType, evxw evxwVar, String str2) {
        this.a = str;
        this.b = messageIdType;
        this.c = evxwVar;
        this.d = str2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR 
      (null java.lang.String)
      (null com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType)
      (null evxw)
      (null java.lang.String)
     A[MD:(java.lang.String, com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType, evxw, java.lang.String):void (m)] (LINE:3) call: zpa.<init>(java.lang.String, com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType, evxw, java.lang.String):void type: THIS */
    public /* synthetic */ zpa(byte[] bArr) {
        this(null, null, null, null);
    }
}
