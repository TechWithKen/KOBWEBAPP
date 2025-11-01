package org.example.app.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.*
import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.foundation.layout.*
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.graphics.*
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.alignItems
import com.varabyte.kobweb.compose.ui.modifiers.backgroundColor
import com.varabyte.kobweb.compose.ui.modifiers.border
import com.varabyte.kobweb.compose.ui.modifiers.borderRadius
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxSize
import com.varabyte.kobweb.compose.ui.modifiers.fontFamily
import com.varabyte.kobweb.compose.ui.modifiers.fontSize
import com.varabyte.kobweb.compose.ui.modifiers.fontWeight
import com.varabyte.kobweb.compose.ui.modifiers.height
import com.varabyte.kobweb.compose.ui.modifiers.justifyContent
import com.varabyte.kobweb.compose.ui.modifiers.margin
import com.varabyte.kobweb.compose.ui.modifiers.outline
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.modifiers.size
import com.varabyte.kobweb.compose.ui.modifiers.verticalAlign
import com.varabyte.kobweb.compose.ui.modifiers.width
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.silk.components.graphics.Image
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.Color
import org.jetbrains.compose.web.css.JustifyContent
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.backgroundImage
import org.jetbrains.compose.web.css.border
import org.jetbrains.compose.web.css.height
import org.jetbrains.compose.web.css.padding
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.width
import org.jetbrains.compose.web.dom.Button
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.Input
import org.jetbrains.compose.web.dom.Label
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextArea
import org.w3c.fetch.RequestInit
import kotlin.js.json


@Page
@Composable
fun Login(){
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var emailAddress by remember { mutableStateOf("") }
    var userMessage by remember { mutableStateOf("") }
    var showAlert by remember {mutableStateOf(false)}
    var status by remember {mutableStateOf("")}

    Column(modifier = Modifier
        .backgroundColor(Colors.White)
        .border(4.px, LineStyle.Solid, Colors.Blue)
        .padding(0.px)
        .margin(100.px),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
            H1{Text("IShowCase")}

            H2 {
                Text(value="Send US A MESSAGE $firstName $lastName")
            }

            Column(verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
                Row{
                    Input(
                        type = InputType.Text,
                        attrs = Modifier.padding(leftRight = 30.px)
                            .fontSize(14.px)
                            .borderRadius(5.px)
                            .outline(
                                width = 0.px,
                                color = Colors.Transparent,
                                style = LineStyle.None
                            )
                            .fontFamily("Helvetica", "Courier New")
                            .fontWeight(12)
                            .margin(5.px)
                            .padding(10.px)
                            .toAttrs {
                                placeholder("Enter your First Name")
                                onInput {
                                    firstName = it.value
                                }

                            }

                    )
                    Input(
                        type = InputType.Text,
                        attrs = Modifier
                            .fontSize(14.px)
                            .borderRadius(5.px)
                            .outline(
                                width = 0.px,
                                color = Colors.Transparent,
                                style = LineStyle.None
                            )
                            .fontFamily("Helvetica", "Courier New")
                            .fontWeight(12)
                            .margin(5.px)
                            .padding(10.px)
                            .toAttrs {
                                placeholder("Enter your Last Name")
                                onInput {
                                    lastName = it.value
                                }

                            }

                    )
                }
                Input(
                    type = InputType.Email,
                    attrs = Modifier.padding(leftRight = 30.px)
                        .fillMaxWidth()
                        .fontSize(14.px)
                        .outline(
                            width = 0.px,
                            color = Colors.Transparent,
                            style = LineStyle.None
                        )
                        .fontFamily("Helvetica", "Courier New")
                        .fontWeight(12)
                        .borderRadius(5.px)
                        .margin(5.px)
                        .padding(10.px)
                        .toAttrs {
                            placeholder("Enter your Email Address")
                            onInput {
                                emailAddress = it.value
                            }

                        }

                )
                TextArea {
                    value(userMessage)
                    placeholder("Leave a message")
                    onInput { event ->
                        userMessage = event.value
                    }
                }
                Button(
                    onClick = {
                        showAlert =  true
                        window.fetch("https://api.emailjs.com/api/v1.0/email/send",
                            RequestInit(
                                method = "POST",
                                headers = json("Content-Type" to "application/json"),
                                body = JSON.stringify(json(
                                    "service_id" to "service_8tdq5ro",
                                    "template_id" to "template_sdu893d",
                                    "user_id" to "qCKTP1z0EE8AOgz0x",
                                    "template_params" to json(
                                        "email" to emailAddress,
                                        "message" to userMessage
                                ))
                            )))
                    },
                    enabled = firstName.isNotBlank() && lastName.isNotBlank() && emailAddress.isNotBlank() && userMessage.isNotBlank(),
                    modifier = Modifier
                        .margin(10.px)
                        .padding(5.px)
                        .backgroundColor(Colors.White)
                        .border(2.px, LineStyle.Solid, Colors.Blue)

                ){
                    Text(value = "Send Message")
                }
                if (showAlert){
                    Text("Your Message has been Successfully sent!")
                }


            }

        }

}