package com.google.android.rcs.client.messaging.data;

import defpackage.efjm;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_IsComposingMessage extends IsComposingMessage {
    private final efjm a;
    private final Optional b;
    private final Optional c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_IsComposingMessage(efjm efjmVar, Optional optional, Optional optional2) {
        this.a = efjmVar;
        this.b = optional;
        this.c = optional2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.IsComposingMessage
    public final efjm a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.IsComposingMessage
    public final Optional b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.IsComposingMessage
    public final Optional c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IsComposingMessage) {
            IsComposingMessage isComposingMessage = (IsComposingMessage) obj;
            if (this.a.equals(isComposingMessage.a()) && this.b.equals(isComposingMessage.b()) && this.c.equals(isComposingMessage.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.c;
        Optional optional2 = this.b;
        return "IsComposingMessage{state=" + this.a.toString() + ", refresh=" + String.valueOf(optional2) + ", timestamp=" + String.valueOf(optional) + "}";
    }
}
