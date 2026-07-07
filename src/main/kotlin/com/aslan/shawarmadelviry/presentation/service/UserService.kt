package com.aslan.shawarmadelviry.presentation.service

import com.aslan.shawarmadelviry.data.repoImpls.collectionFrw.UserRepoImpl
import com.aslan.shawarmadelviry.domain.interractor.UserInterractor
import com.aslan.shawarmadelviry.domain.repo.UserRepo
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.context.ApplicationContext
import org.springframework.context.ApplicationContextAware
import org.springframework.stereotype.Service

@Service
class UserService(
    @Qualifier("URwNPJT") private val orderRepo: UserRepo
) : UserInterractor(orderRepo)