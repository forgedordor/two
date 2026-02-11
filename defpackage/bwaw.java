package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwaw extends bwkb {
    public final ChatMessage a;
    private final eyfx b;
    private final Optional c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwaw(eyfx eyfxVar, ChatMessage chatMessage, Optional optional) {
        this.b = eyfxVar;
        this.a = chatMessage;
        this.c = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkb
    public final ChatMessage a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkb
    public final eyfx b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkb
    public final Optional c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bwkb) {
            bwkb bwkbVar = (bwkb) obj;
            eyfx eyfxVar = this.b;
            if (eyfxVar != null ? eyfxVar.equals(bwkbVar.b()) : bwkbVar.b() == null) {
                ChatMessage chatMessage = this.a;
                if (chatMessage != null ? chatMessage.equals(bwkbVar.a()) : bwkbVar.a() == null) {
                    if (this.c.equals(bwkbVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        eyfx eyfxVar = this.b;
        int iHashCode = eyfxVar == null ? 0 : eyfxVar.hashCode();
        ChatMessage chatMessage = this.a;
        return ((((iHashCode ^ 1000003) * 1000003) ^ (chatMessage != null ? chatMessage.hashCode() : 0)) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.c;
        ChatMessage chatMessage = this.a;
        return "SecretMessageAndReceipt{decryptedSecretMessage=" + String.valueOf(this.b) + ", receiptToSend=" + String.valueOf(chatMessage) + ", reasonForAborting=" + optional.toString() + "}";
    }
}
