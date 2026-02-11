package defpackage;

import com.google.android.apps.messaging.multishare.chip.ChipData;
import com.google.android.apps.messaging.multishare.chip.ChipId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afnc implements afmy {
    private final List a;
    private final Set b;
    private final ChipData c;
    private final ChipData d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public afnc() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afmy
    public final ChipData a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afmy
    public final ChipData b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afmy
    public final List c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.afmy
    public final boolean d(ajou ajouVar) {
        ekqh it = ajouVar.b().iterator();
        it.getClass();
        while (it.hasNext()) {
            if (f(((ajpk) it.next()).a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afmy
    public final boolean e(ConversationId conversationId) {
        Set set = this.b;
        if (set.isEmpty()) {
            return false;
        }
        return set.contains(new ChipId.Conversation(conversationId));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afnc)) {
            return false;
        }
        afnc afncVar = (afnc) obj;
        return fdbq.f(this.a, afncVar.a) && fdbq.f(this.b, afncVar.b) && fdbq.f(this.c, afncVar.c) && fdbq.f(this.d, afncVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afmy
    public final boolean f(alqm alqmVar) {
        Set set = this.b;
        if (set.isEmpty()) {
            return false;
        }
        return set.contains(new ChipId.Identity(alqmVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        ChipData chipData = this.c;
        int iHashCode2 = ((iHashCode * 31) + (chipData == null ? 0 : chipData.hashCode())) * 31;
        ChipData chipData2 = this.d;
        return iHashCode2 + (chipData2 != null ? chipData2.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ContactSelectionStateImpl(allChipList=" + this.a + ", allIdentities=" + this.b + ", lastAddedChip=" + this.c + ", lastRemovedChip=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afnc(List list, Set set, ChipData chipData, ChipData chipData2) {
        list.getClass();
        set.getClass();
        this.a = list;
        this.b = set;
        this.c = chipData;
        this.d = chipData2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo) : (r2v0 java.util.List))
      (wrap:java.util.Set:?: TERNARY null = ((wrap:int:0x0006: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.Set:0x000a: SGET  A[WRAPPED] fcvq.a fcvq) : (r3v0 java.util.Set))
      (null com.google.android.apps.messaging.multishare.chip.ChipData)
      (null com.google.android.apps.messaging.multishare.chip.ChipData)
     A[MD:(java.util.List, java.util.Set, com.google.android.apps.messaging.multishare.chip.ChipData, com.google.android.apps.messaging.multishare.chip.ChipData):void (m)] (LINE:3) call: afnc.<init>(java.util.List, java.util.Set, com.google.android.apps.messaging.multishare.chip.ChipData, com.google.android.apps.messaging.multishare.chip.ChipData):void type: THIS */
    public /* synthetic */ afnc(List list, Set set, int i) {
        this((i & 1) != 0 ? fcvo.a : list, (i & 2) != 0 ? fcvq.a : set, null, null);
    }
}
