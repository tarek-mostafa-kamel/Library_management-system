


provider "aws" {
region = var.aws_region
}
data "aws_ami" "amazon_linux" {
most_recent = true
owners      = ["amazon"]

filter {
    name   = "name"
    values = ["al2023-ami-2023.*-kernel-*-x86_64"]
}

filter {
    name   = "architecture"
    values = ["x86_64"]
}
}
resource "aws_security_group" "library_sg" {
name        = "library-security-group"
description = "Allow SSH access"

ingress {
    description = "SSH"
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = [var.my_ip]
}

egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
}
}
resource "aws_instance" "library_server" {
ami           = data.aws_ami.amazon_linux.id
instance_type = "t2.micro"

key_name               = var.key_name
vpc_security_group_ids = [aws_security_group.library_sg.id]

user_data = <<-EOF
    #!/bin/bash
    dnf update -y
    dnf install -y docker git
    systemctl enable docker
    systemctl start docker
    usermod -aG docker ec2-user
EOF
}