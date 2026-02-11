package com.google.android.rcs.client.messaging;

import android.app.PendingIntent;
import defpackage.ekgb;
import defpackage.ekjz;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_CreateGroupRequest extends CreateGroupRequest {
    private final PendingIntent a;
    private final String b;
    private final String c;
    private final ekgb d;
    private final Optional e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_CreateGroupRequest(PendingIntent pendingIntent, String str, String str2, ekgb ekgbVar, Optional optional) {
        this.a = pendingIntent;
        this.b = str;
        this.c = str2;
        this.d = ekgbVar;
        this.e = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.CreateGroupRequest
    public final PendingIntent a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.CreateGroupRequest
    public final ekgb b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.CreateGroupRequest
    public final Optional c() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.CreateGroupRequest
    public final String d() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.CreateGroupRequest
    public final String e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CreateGroupRequest) {
            CreateGroupRequest createGroupRequest = (CreateGroupRequest) obj;
            if (this.a.equals(createGroupRequest.a()) && this.b.equals(createGroupRequest.d()) && this.c.equals(createGroupRequest.e()) && ekjz.h(this.d, createGroupRequest.b()) && this.e.equals(createGroupRequest.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.e;
        ekgb ekgbVar = this.d;
        return "CreateGroupRequest{intent=" + this.a.toString() + ", id=" + this.b + ", subject=" + this.c + ", member=" + ekgbVar.toString() + ", opaqueData=" + String.valueOf(optional) + "}";
    }
}
