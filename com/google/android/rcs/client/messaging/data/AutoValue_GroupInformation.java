package com.google.android.rcs.client.messaging.data;

import defpackage.ekgb;
import defpackage.ekjz;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_GroupInformation extends GroupInformation {
    private final String a;
    private final String b;
    private final String c;
    private final ekgb d;
    private final Optional e;
    private final Optional f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_GroupInformation(String str, String str2, String str3, ekgb ekgbVar, Optional optional, Optional optional2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ekgbVar;
        this.e = optional;
        this.f = optional2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final ekgb a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final Optional b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final Optional c() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final String d() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final String e() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GroupInformation) {
            GroupInformation groupInformation = (GroupInformation) obj;
            if (this.a.equals(groupInformation.e()) && this.b.equals(groupInformation.f()) && this.c.equals(groupInformation.d()) && ekjz.h(this.d, groupInformation.a()) && this.e.equals(groupInformation.b()) && this.f.equals(groupInformation.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.data.GroupInformation
    public final String f() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode();
    }
}
