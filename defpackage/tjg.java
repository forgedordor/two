package defpackage;

import com.google.android.apps.messaging.blockandreportspam.ui.dialog.BlockAndReportSpamCallbacks;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class tjg extends tld {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final Boolean g;
    public final Boolean h;
    public final Integer i;
    public final BlockAndReportSpamCallbacks.ParticipantBlockAndSpamStatus j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tjg(String str, String str2, String str3, int i, boolean z, boolean z2, Boolean bool, Boolean bool2, Integer num, BlockAndReportSpamCallbacks.ParticipantBlockAndSpamStatus participantBlockAndSpamStatus) {
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null displayDestination");
        }
        this.b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null conversationId");
        }
        this.c = str3;
        this.d = i;
        this.e = z;
        this.f = z2;
        this.g = bool;
        this.h = bool2;
        this.i = num;
        this.j = participantBlockAndSpamStatus;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final BlockAndReportSpamCallbacks.ParticipantBlockAndSpamStatus b() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final Boolean c() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final Boolean d() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final Integer e() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        Boolean bool;
        Boolean bool2;
        Integer num;
        BlockAndReportSpamCallbacks.ParticipantBlockAndSpamStatus participantBlockAndSpamStatus;
        if (obj == this) {
            return true;
        }
        if (obj instanceof tld) {
            tld tldVar = (tld) obj;
            tldVar.k();
            String str = this.a;
            if (str != null ? str.equals(tldVar.h()) : tldVar.h() == null) {
                if (this.b.equals(tldVar.g()) && this.c.equals(tldVar.f()) && this.d == tldVar.a() && this.e == tldVar.i() && this.f == tldVar.j() && ((bool = this.g) != null ? bool.equals(tldVar.c()) : tldVar.c() == null) && ((bool2 = this.h) != null ? bool2.equals(tldVar.d()) : tldVar.d() == null) && ((num = this.i) != null ? num.equals(tldVar.e()) : tldVar.e() == null) && ((participantBlockAndSpamStatus = this.j) != null ? participantBlockAndSpamStatus.equals(tldVar.b()) : tldVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final String f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final String g() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final String h() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((((((((((((str == null ? 0 : str.hashCode()) ^ (-722379962)) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ (true != this.e ? 1237 : 1231)) * 1000003) ^ (true == this.f ? 1231 : 1237)) * 1000003;
        Boolean bool = this.g;
        int iHashCode2 = (iHashCode ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        Boolean bool2 = this.h;
        int iHashCode3 = (iHashCode2 ^ (bool2 == null ? 0 : bool2.hashCode())) * 1000003;
        Integer num = this.i;
        int iHashCode4 = (iHashCode3 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        BlockAndReportSpamCallbacks.ParticipantBlockAndSpamStatus participantBlockAndSpamStatus = this.j;
        return iHashCode4 ^ (participantBlockAndSpamStatus != null ? participantBlockAndSpamStatus.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final boolean i() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tld
    public final boolean j() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Input{type=PARTICIPANT, targetParticipantId=" + this.a + ", displayDestination=" + this.b + ", conversationId=" + this.c + ", anchorViewId=" + this.d + ", block=" + this.e + ", reportSpam=" + this.f + ", originalBlockStatus=" + this.g + ", originalSpamStatus=" + this.h + ", originalSpamSources=" + this.i + ", participantBlockAndSpamStatus=" + String.valueOf(this.j) + "}";
    }

    @Override // defpackage.tld
    public final void k() {
    }
}
