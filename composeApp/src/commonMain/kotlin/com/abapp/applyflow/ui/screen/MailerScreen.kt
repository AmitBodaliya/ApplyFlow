package com.abapp.applyflow.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abapp.applyflow.encodeUrl
import com.abapp.applyflow.openLink
import com.abapp.applyflow.sendMailWithAttachment
import com.abapp.applyflow.ui.composable.StepIndicator
import com.abapp.applyflow.ui.screen.mailer.MailerInput
import com.abapp.applyflow.ui.screen.mailer.MailerResume
import com.abapp.applyflow.ui.screen.mailer.MailerReview
import com.abapp.applyflow.ui.screen.mailer.MailerTemplate
import com.abapp.applyflow.viewmodel.AppViewModel
import kotlinx.coroutines.FlowPreview


@OptIn(FlowPreview::class)
@Composable
fun MailerScreen(
    appViewModel: AppViewModel
) {

    //from mail
    val fromMailList = listOf(
        Pair("amitbodaliya@gmail.com", "amitbodaliya@gmail.com"),
        Pair("amitbodaliyadev@gmail.com", "amitbodaliyadev@gmail.com"),
    )





    //tab
    val currentStep = appViewModel.currentStep

    //data
    val fromMail = appViewModel.fromMail
    val toMail = appViewModel.toMail
    val mailTemplate = appViewModel.mailTemplate
    val resume = appViewModel.resume






    //on send mail
    fun onSendMail(){
        val openL = "mailto:$toMail?subject=${mailTemplate?.subject?.encodeUrl()}&body=${mailTemplate?.body?.encodeUrl()}"
        openLink(openL)

//        sendMailWithAttachment(
//            to = toMail,
//            subject = mailTemplate?.subject?.encodeUrl() ?: "",
//            body = mailTemplate?.body?.encodeUrl() ?: "",
//            filePath = ""
//        )
    }




    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        StepIndicator(
            currentStep = currentStep,
            totalSteps = 4,
        )

        Spacer(Modifier.height(8.dp))


        //step
        when (currentStep){
            1 -> {
                MailerInput(
                    fromMail = fromMail,
                    fromMailList = fromMailList,
                    toMail = toMail,
                    onFromMailChange = {
                        appViewModel.setFromMail(it)
                    },
                    onToMailChange = {
                        appViewModel.setToMail(it)
                    },
                    onNext = {
                        appViewModel.incrementCurrentStep()
                    }
                )
            }
            2 -> {
                MailerTemplate(
                    mailTemplate = mailTemplate,
                    onMailTemplateChange = {
                        appViewModel.setMailTemplate(it)
                    },
                    onNext = {
                        appViewModel.incrementCurrentStep()
                    }
                )

            }

            3 -> {
                MailerResume(
                    resume = resume,
                    onResumeSelect = {
                        appViewModel.setResume(it)
                    },
                    onNext = {
                        appViewModel.incrementCurrentStep()
                    }
                )
            }

            4 -> {
                MailerReview(
                    fromMail = fromMail,
                    toMail = toMail,
                    mailTemplate = mailTemplate,
                    resume = resume,
                    onEdit = {
                        appViewModel.setCurrentStep(1)
                    },
                    onSend = {
                        onSendMail()
                    }
                )
            }

            else -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Something went Wrong!",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }


    }
}

