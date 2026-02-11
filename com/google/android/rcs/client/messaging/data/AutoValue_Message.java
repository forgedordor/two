package com.google.android.rcs.client.messaging.data;

import defpackage.ekgb;
import defpackage.ekjz;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_Message extends Message {
    public final String a;
    private final RcsDestinationId b;
    private final ekgb c;
    private final Optional d;
    private final Optional e;
    private final ekgb f;
    private final Optional g;
    private final Optional h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_Message(String str, RcsDestinationId rcsDestinationId, ekgb ekgbVar, Optional optional, Optional optional2, ekgb ekgbVar2, Optional optional3, Optional optional4) {
        this.a = str;
        this.b = rcsDestinationId;
        this.c = ekgbVar;
        this.d = optional;
        this.e = optional2;
        this.f = ekgbVar2;
        this.g = optional3;
        this.h = optional4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final RcsDestinationId a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final ekgb b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final ekgb c() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final Optional d() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final Optional e() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Message) {
            Message message = (Message) obj;
            if (this.a.equals(message.h()) && this.b.equals(message.a()) && ekjz.h(this.c, message.b()) && this.d.equals(message.g()) && this.e.equals(message.f()) && ekjz.h(this.f, message.c()) && this.g.equals(message.e()) && this.h.equals(message.d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final Optional f() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final Optional g() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.Message
    public final String h() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }
}
