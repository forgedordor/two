package defpackage;

import java.util.HashSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxrm {
    final Set a = new HashSet();
    final Set b = new HashSet();
    final Set c = new HashSet();
    final Set d = new HashSet();
    final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxrm(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String a() {
        int i = this.e;
        return i != 1 ? i != 2 ? "Participant" : "Conversation" : "Message";
    }
}
