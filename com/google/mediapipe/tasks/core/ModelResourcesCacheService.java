package com.google.mediapipe.tasks.core;

import com.google.mediapipe.framework.GraphService;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ModelResourcesCacheService implements GraphService<ModelResourcesCache> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [long, java.lang.Object] */
    @Override // com.google.mediapipe.framework.GraphService
    public final /* bridge */ /* synthetic */ void installServiceObject(long j, ModelResourcesCache modelResourcesCache) {
        ModelResourcesCache modelResourcesCache2 = modelResourcesCache;
        nativeInstallServiceObject(j, modelResourcesCache2.b.get() ? modelResourcesCache2.a : 0L);
    }

    public native void nativeInstallServiceObject(long j, long j2);
}
